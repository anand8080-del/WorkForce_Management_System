
package com.project.Workforce.Management.System.ssfileservice;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.project.Workforce.Management.System.ssfiledto.FileUploadResponse;
import com.project.Workforce.Management.System.ssfiledto.UploadedFileResponse;
import com.project.Workforce.Management.System.ssfileexception.FileNotFoundException;
import com.project.Workforce.Management.System.ssfileexception.FileStorageException;
import com.project.Workforce.Management.System.ssfilentity.UploadFile;
import com.project.Workforce.Management.System.ssfilerepository.fileRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class FileServiceImpl {

    private final fileRepository fileRepo;

    public FileUploadResponse uploadFiles(MultipartFile[] files) {

        List<UploadedFileResponse> uploadedFiles = new ArrayList<>();

        for (MultipartFile file : files) {

            if (file.isEmpty()) {
                throw new FileStorageException("File cannot be empty");
            }

            String originalFileName = file.getOriginalFilename();

            if (originalFileName == null || originalFileName.isBlank()) {
                throw new FileStorageException("Invalid file name");
            }

            String fileName = java.nio.file.Paths
                    .get(originalFileName)
                    .getFileName()
                    .toString();

            try {

                byte[] fileData = file.getBytes();

                UploadFile uploadedFile = new UploadFile();

                uploadedFile.setFileName(fileName);
                uploadedFile.setFileType(file.getContentType());

                double MAX_SIZE = 50 * 1024 * 1024;

                uploadedFile.setFileSize(file.getSize());

                if (uploadedFile.getFileSize() > MAX_SIZE) {
                    throw new FileStorageException(
                            "File size exceeds the maximum limit of 50 MB");
                }

                uploadedFile.setActualFile(fileData);
                uploadedFile.setTimeOfUploadedFile(
                        java.time.ZonedDateTime.now());

                fileRepo.save(uploadedFile);

                uploadedFiles.add(
                        new UploadedFileResponse(fileName, file.getSize()));

            } catch (IOException e) {

                throw new FileStorageException(
                        "Could not store file: " + fileName);
            }
        }

        return new FileUploadResponse(
                "Files uploaded successfully", uploadedFiles);
    }

    // METHOD FOR DOWNLOADING A FILE

    public Resource downloadFile(Long id) {

        UploadFile uploadedFile = fileRepo.findById(id)
                .orElseThrow(() -> new FileNotFoundException(
                        "File not found with id: " + id));

        byte[] fileData = uploadedFile.getActualFile();

        if (fileData == null || fileData.length == 0) {

            throw new FileStorageException(
                    "File data is empty for id: " + id);
        }

        return new ByteArrayResource(fileData);
    }

    // METHOD FOR CREATING A ZIP FILE

    public Resource createZip() {

        List<UploadFile> files = fileRepo.findAll();

        if (files.isEmpty()) {

            throw new FileNotFoundException(
                    "No files available to create ZIP");
        }

        try {

            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            ZipOutputStream zos = new ZipOutputStream(baos);

            for (UploadFile file : files) {

                ZipEntry entry = new ZipEntry(file.getFileName());

                zos.putNextEntry(entry);

                zos.write(file.getActualFile());

                zos.closeEntry();
            }

            zos.finish();

            byte[] zipBytes = baos.toByteArray();

            zos.close();
            baos.close();

            return new ByteArrayResource(zipBytes);

        } catch (IOException e) {

            throw new FileStorageException(
                    "Could not create ZIP file");
        }
    }

    // METHOD FOR DELETING A FILE

    public void deleteFile(Long id) {

        UploadFile uploadedFile = fileRepo.findById(id)
                .orElseThrow(() -> new FileNotFoundException(
                        "File not found with id: " + id));

        fileRepo.delete(uploadedFile);
    }

    // METHOD FOR GETTING A FILE BY ID

    public UploadFile getFile(Long id) {

        return fileRepo.findById(id)
                .orElseThrow(() -> new FileNotFoundException(
                        "File not found with id: " + id));
    }
}
