package com.udacity.jwdnd.course1.cloudstorage.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;

import com.udacity.jwdnd.course1.cloudstorage.model.Note;

@Mapper
public interface NoteMapper {

    @Select("SELECT * FROM NOTES where userid=#{userId}")
    public List<Note> getByUserId(int userId);

    @Insert("INSERT INTO NOTES (noteTitle, noteDescription, userId) VALUES(#{noteTitle}, #{noteDescription}, #{userId})")
    @SelectKey(statement = "SELECT notes_noteid_seq.last_value FROM notes_noteid_seq", before = false, resultType = Integer.class, keyProperty = "noteId")
    public int create(Note note);

    @Update("UPDATE NOTES SET notetitle=#{noteTitle}, notedescription=#{noteDescription} WHERE noteid=#{noteId} AND userid=#{userId}")
    public int update(Note note);

    @Delete("DELETE FROM NOTES where userId = #{userId} AND noteId = #{noteId}")
    public int delete(int noteId, int userId);

}

