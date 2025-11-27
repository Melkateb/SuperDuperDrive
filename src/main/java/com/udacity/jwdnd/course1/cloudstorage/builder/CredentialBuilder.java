package com.udacity.jwdnd.course1.cloudstorage.builder;

import org.springframework.stereotype.Component;

import com.udacity.jwdnd.course1.cloudstorage.dto.CredentialDTO;
import com.udacity.jwdnd.course1.cloudstorage.model.Credential;

@Component
public class CredentialBuilder {

    public Credential buildCredential(CredentialDTO credentialDTO) {
        Credential credential = new Credential();
        credential.setUsername(credentialDTO.getUsername());
        credential.setPassword(credentialDTO.getPassword());
        credential.setUrl(credentialDTO.getUrl());
        return credential;
    }

}
