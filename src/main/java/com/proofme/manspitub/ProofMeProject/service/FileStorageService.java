package com.proofme.manspitub.ProofMeProject.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface FileStorageService {
	
	
	/**
	 * Guarda un archivo y devuelve URL pública o ruta de acceso
	 * De momento guardamos en local
	 */
	String store(MultipartFile file, String type);

}
