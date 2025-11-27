package com.udacity.jwdnd.course1.cloudstorage.services;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

import org.springframework.stereotype.Service;

import com.udacity.jwdnd.course1.cloudstorage.mapper.CredentialMapper;
import com.udacity.jwdnd.course1.cloudstorage.model.Credential;

@Service
public class CredentialService {

    private final CredentialMapper credentialMapper;
    private final EncryptionService encryptionService;
    private final String encryptionKey = "MyUltraSecretJwtKey!123@";

    public CredentialService(CredentialMapper credentialMapper, EncryptionService encryptionService) {
        this.credentialMapper = credentialMapper;
        this.encryptionService = encryptionService;
    }

    public List<Credential> getCredentials(int userId) {
        return credentialMapper.getByUserId(userId);
    }

    public Credential getCredential(int userId, int credentialId) {
        Credential credential = credentialMapper.getByUserIdAndCredentialId(userId, credentialId);
        String key = encryptionService.decryptValue(credential.getKey(), encryptionKey);
        String password = encryptionService.decryptValue(credential.getPassword(), key);
        credential.setPassword(password);
        return credential;
    }

    public int createCredential(Credential credential, int userId) {
        Credential createdCredential = new Credential();
        createdCredential.setUserId(userId);
        createdCredential.setUrl(credential.getUrl());
        createdCredential.setUsername(credential.getUsername());
        encryptPassword(createdCredential, credential.getPassword());
        return credentialMapper.create(createdCredential);
    }

    public boolean updateCredential(Credential credential, int credentialId, int userId) {
        Credential updatedCredential = new Credential();
        updatedCredential.setCredentialId(credentialId);
        updatedCredential.setUserId(userId);
        updatedCredential.setUrl(credential.getUrl());
        updatedCredential.setUsername(credential.getUsername());
        encryptPassword(updatedCredential, credential.getPassword());
        return credentialMapper.update(updatedCredential) > 0;
    }

    public boolean deleteCredential(int credentialId, int userId) {
        return credentialMapper.delete(credentialId, userId) > 0;
    }

    private void encryptPassword(Credential credential, String password) {
        String key = generateKey();
        String encryptedKey = encryptionService.encryptValue(key, encryptionKey);
        String encryptedPassword = encryptionService.encryptValue(password, key);
        credential.setKey(encryptedKey);
        credential.setPassword(encryptedPassword);
    }

    public String generateKey() {
        byte[] key = new byte[16];
        SecureRandom random = new SecureRandom();
        random.nextBytes(key);
        return Base64.getEncoder().encodeToString(key);
    }
}
