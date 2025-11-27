package com.udacity.jwdnd.course1.cloudstorage.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;

import com.udacity.jwdnd.course1.cloudstorage.model.Credential;

@Mapper
public interface CredentialMapper {

    @Select("SELECT * FROM CREDENTIALS WHERE userid = #{userId}")
    public List<Credential> getByUserId(int userId);

    @Select("SELECT * FROM CREDENTIALS WHERE userid=#{userId} AND credentialid=#{credentialId}")
    public Credential getByUserIdAndCredentialId(int userId, int credentialId);

    @Insert("INSERT INTO CREDENTIALS (userid, url, username, password, key) VALUES (#{userId}, #{url}, #{username}, #{password}, #{key})")
    @SelectKey(statement = "SELECT credentials_credentialid_seq.last_value FROM credentials_credentialid_seq", before = false, keyProperty = "credentialId", resultType = Integer.class)
    public int create(Credential credential);

    @Update("UPDATE CREDENTIALS SET username=#{username}, password=#{password}, url=#{url},key=#{key} WHERE userid=#{userId} AND credentialid=#{credentialId}")
    public int update(Credential credential);

    @Delete("DELETE FROM CREDENTIALS WHERE credentialid=#{credentialId} AND userid=#{userId}")
    public int delete(int credentialId, int userId);

}
