package com.proofme.manspitub.ProofMeProject.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.proofme.manspitub.ProofMeProject.exception.FileStorageException;
import com.proofme.manspitub.ProofMeProject.service.FileStorageService;

@Service
@Primary
public class LocalFileStorageService implements FileStorageService {

    private static final long MAX_FILE_SIZE = 2 * 1024 * 1024; // 2MB

    @Value("${proofme.upload.dir}")
    private String uploadDir;

    @Override
    public String store(MultipartFile file) {

        if (file == null) {
            throw new FileStorageException("No se ha enviado ningún archivo");
        }

        if (file.isEmpty()) {
            throw new FileStorageException("El archivo está vacío");
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new FileStorageException("El archivo supera el tamaño máximo permitido (2MB)");
        }

        try {
            String originalName = file.getOriginalFilename();
            String extension = getExtension(originalName);
            String filename = UUID.randomUUID() + extension;

            Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(uploadPath);

            Path targetPath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), targetPath);

            return "/uploads/" + filename;

        } catch (IOException e) {
            throw new FileStorageException("Error al almacenar el archivo");
        }
    }

    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf("."));
    }
}
