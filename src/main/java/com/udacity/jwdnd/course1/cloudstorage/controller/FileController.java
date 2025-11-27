package com.udacity.jwdnd.course1.cloudstorage.controller;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.udacity.jwdnd.course1.cloudstorage.builder.FileBuilder;
import com.udacity.jwdnd.course1.cloudstorage.model.File;
import com.udacity.jwdnd.course1.cloudstorage.model.User;
import com.udacity.jwdnd.course1.cloudstorage.services.FileService;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;
import com.udacity.jwdnd.course1.cloudstorage.services.HomeService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping("/home/files")
public class FileController {

    private final UserService userService;
    private final FileService fileService;
    private final FileBuilder fileBuilder;
    private final HomeService homeService;

    @GetMapping("/{fileId}")
    public ResponseEntity<InputStreamResource> viewFile(@PathVariable String fileId) {
        User user = userService.getSessionUser();
        File file = fileService.getFile(Integer.valueOf(fileId), user.getUserId());
        var fileStream = new InputStreamResource(new ByteArrayInputStream(file.getFileData()));
        return ResponseEntity.ok().contentType(MediaType.valueOf(file.getContentType())).body(fileStream);
    }

    @PostMapping
    public String uploadFile(@RequestParam(required = false) MultipartFile fileUpload, Model model) {
        if (fileUpload == null || fileUpload.getSize() == 0) {
            return homeService.onErrorResult("Please select a file", model, "files");
        }
        if (fileUpload.getOriginalFilename().equals("")) {
            return homeService.onErrorResult("Please fill the file name", model, "files");
        }

        File file;
        try {
            file = fileBuilder.buildFile(fileUpload);
        } catch (IOException exception) {
            return homeService.onErrorResult("Unparseable file", model, "files");
        } catch (Throwable exception) {
            return homeService.onErrorResult("General error", model, "files");
        }
        
        long maxFileSize = 1L * 1024 * 1024;
        if (fileUpload.getSize() > maxFileSize) {
            return homeService.onErrorResult("File size cannot exceed 1MB", model, "files");
        }

        User user = userService.getSessionUser();
        if (fileService.isFileExist(user.getUserId(), fileUpload.getOriginalFilename())) {
            return homeService.onErrorResult("Filename is already used", model, "files");
        }

        int fileId = fileService.createFile(file, user.getUserId());
        if (fileId <= 0) {
            return homeService.onErrorResult("Database error", model, "files");
        }
        return homeService.onSuccessResult(model, "files");
    }

    @GetMapping("/delete/{fileId}")
    public String deleteFile(@PathVariable String fileId, Model model) {
        User user = userService.getSessionUser();
        if (!fileService.deleteFile(Integer.valueOf(fileId), user.getUserId())) {
            return homeService.onErrorResult("Unable to delete the file", model, "files");
        }
        return homeService.onSuccessResult(model, "files");
    }
}
