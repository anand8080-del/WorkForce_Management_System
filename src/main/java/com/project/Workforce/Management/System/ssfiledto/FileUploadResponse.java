package com.project.Workforce.Management.System.ssfiledto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FileUploadResponse {

    private String message;
    private List<UploadedFileResponse> files;


}