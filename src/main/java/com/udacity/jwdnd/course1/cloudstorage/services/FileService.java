package com.udacity.jwdnd.course1.cloudstorage.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.udacity.jwdnd.course1.cloudstorage.mapper.FileMapper;
import com.udacity.jwdnd.course1.cloudstorage.model.File;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class FileService {
    private final FileMapper fileMapper;

    public boolean isFileExist(int userId, String filename) {
        return fileMapper.isFileExist(userId, filename);
    }

    public List<File> getFiles(int userId) {
        return fileMapper.getFilesByUserId(userId);
    }

    public File getFile(int fileId, int userId) {
        return fileMapper.getByFileIdAndUserId(fileId, userId);
    }

    public int createFile(File file, int userId) {
        if (userId <= 0 || file == null)
            return 0;
        File newFile = new File(0, file.getFilename(), file.getContentType(), file.getFileSize(), userId,
                file.getFileData());
        return fileMapper.create(newFile);
    }

    public boolean deleteFile(int fileId, int userId) {
        return fileMapper.delete(fileId, userId) > 0;
    }
}
