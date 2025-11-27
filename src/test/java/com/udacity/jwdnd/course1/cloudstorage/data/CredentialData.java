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
public class CredentialData extends AppData {
    private String url;
    private String username;
    private String password;

    public static CredentialData getFromMap(Map<String, Object> map) {
        return new CredentialData((String) map.get("url"), (String) map.get("username"), (String) map.get("password"));
    }

    public static boolean isMappable(Map<String, Object> map) {
        return map.containsKey("url") && map.containsKey("username") && map.containsKey("password");
    }

    public Map<String, Object> mapped() {
        return new HashMap<String, Object>() {
            {
                put("url", url);
                put("username", username);
                put("password", password);
            }
        };
    }
}