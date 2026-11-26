
package com.project.Workforce.Management.System.ssfilecontroller;

import java.io.IOException;

import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.project.Workforce.Management.System.ssfiledto.FileUploadResponse;
import com.project.Workforce.Management.System.ssfilentity.UploadFile;
import com.project.Workforce.Management.System.ssfileexception.FileStorageException;
import com.project.Workforce.Management.System.ssfileservice.FileServiceImpl;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileServiceImpl fileService;

    // Constructor Injection
    public FileController(FileServiceImpl fileService) {
        this.fileService = fileService;
    }

    // API FOR UPLOADING MULTIPLE FILES

    @PostMapping("/upload")
    public ResponseEntity<FileUploadResponse> uploadFiles(
            @RequestParam("files") MultipartFile[] files) {

        FileUploadResponse response = fileService.uploadFiles(files);

        return ResponseEntity.ok(response);
    }
    

    // API FOR DOWNLOADING FILE BY ID

    @GetMapping("/download-by-id/{id}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable Long id) {

        UploadFile file = fileService.getFile(id);

        Resource resource = fileService.downloadFile(id);

        String contentType = file.getFileType();

        if (contentType == null || contentType.isBlank()) {
            contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + file.getFileName() + "\""
                )
                .body(resource);
    }

    // API FOR CREATING AND DOWNLOADING ZIP FILE

    @GetMapping("/create-zip")
    public ResponseEntity<Resource> createZip() {

        Resource resource = fileService.createZip();

        try {

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType("application/zip"))
                    .contentLength(resource.contentLength())
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"files.zip\""
                    )
                    .body(resource);

        } catch (IOException e) {

            throw new FileStorageException("Could not read ZIP file");
        }
    }

    // API FOR DELETING FILE BY ID

    @DeleteMapping("/delete-file-by-id/{id}")
    public ResponseEntity<String> deleteFile(
            @PathVariable Long id) {

        fileService.deleteFile(id);

        return ResponseEntity.ok("File deleted successfully");
    }

}
