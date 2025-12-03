package com.example.sghss.service;

import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;

@Service
public class HashService {

    public String sha256(Path arquivo) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(Files.readAllBytes(arquivo));
        return HexFormat.of().formatHex(hash);
    }
}
