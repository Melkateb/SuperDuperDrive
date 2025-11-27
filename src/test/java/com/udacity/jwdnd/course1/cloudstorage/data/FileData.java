package com.udacity.jwdnd.course1.cloudstorage.data;

import java.util.HashMap;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
public class FileData extends AppData{
    private String filename;

    public static FileData getFromMap(Map<String, Object> data){
        return new FileData((String)data.get("filename"));
    }

    public static boolean isMappable(Map<String, Object> map) {
        return map.containsKey("filename");
    }

    public Map<String, Object> mapped(){
        return new HashMap<String, Object>() {{
            put("filename", filename);
        }};
    }

}