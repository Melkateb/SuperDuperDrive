package com.udacity.jwdnd.course1.cloudstorage.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;

import com.udacity.jwdnd.course1.cloudstorage.model.File;

@Mapper
public interface FileMapper {

    @Select("SELECT EXISTS(SELECT 1 FROM FILES WHERE userId = #{userId} and filename = #{filename})")
    public boolean isFileExist(int userId, String filename);

    @Select("SELECT * FROM FILES WHERE fileid = #{fileId} AND userid = #{userId}")
    public File getByFileIdAndUserId(int fileId, int userId);

    @Select("SELECT filename, contenttype, userid, filesize, fileid FROM FILES WHERE userId = #{userId}")
    public List<File> getFilesByUserId(int userId);

    @Insert("INSERT INTO FILES (filename, contenttype, filesize, userid, filedata) VALUES (#{filename}, #{contentType}, #{fileSize}, #{userId}, #{fileData})")
    @SelectKey(statement = "SELECT files_fileid_seq.last_value FROM files_fileid_seq", keyProperty = "fileId", resultType = Integer.class, before = false)
    public int create(File file);
    
    @Delete("DELETE FROM FILES where fileId = #{fileId} AND userId = #{userId}")
    public int delete(int fileId, int userId);

}
