package com.udacity.jwdnd.course1.cloudstorage.builder;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.udacity.jwdnd.course1.cloudstorage.model.File;

@Component
public class FileBuilder {

    public File buildFile(MultipartFile multipartFile) throws IOException {
        File file = new File();
        file.setFilename(multipartFile.getOriginalFilename());
        file.setFileSize(Long.toString(multipartFile.getSize()));
        file.setContentType(multipartFile.getContentType());
        file.setFileData(multipartFile.getBytes());
        return file;
    }

}
