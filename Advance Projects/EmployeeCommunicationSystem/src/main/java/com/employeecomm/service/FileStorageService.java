package com.employeecomm.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileStorageService 
{
	@Value("${app.upload.dir}")
	private String uploadDir;
	
	private static final long MAX_FILE_SIZE = 5 *1024 * 1024;
	
	public String storeFile(MultipartFile file)
	{
		if(file==null || file.isEmpty())
			throw new IllegalArgumentException("Empty file is not allowed!!");
		
		if(file.getSize() > MAX_FILE_SIZE)
			throw new IllegalArgumentException("Empty size cannot exceed 5 MB!!");
		
		String originalName = file.getOriginalFilename();
		
		if(originalName == null || 
				originalName.contains("/") 
				|| originalName.contains("\\")
				|| originalName.contains(".."))
		{
			throw new IllegalArgumentException("Invalid filename!!");
		}
		
		String extension = originalName.substring(
				originalName.lastIndexOf(".")+1).toLowerCase();
		
		if(!extension.matches("pdf|docx|jpg|jpeg|png"))
			throw new IllegalArgumentException("Unsupported File Format!!");
		
		String storedName = UUID.randomUUID()+"."+extension;
		
		Path directory = Paths.get(uploadDir).toAbsolutePath()
				.normalize();
		
		try {
			Files.createDirectories(directory);
			
			Path destination = directory.resolve(directory);
			
			if(!destination.startsWith(directory))
				throw new SecurityException("Invalid File Path!!");
			
			Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);
			
			return destination.toString();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}
	
	public void deleteFile(String filePath)
	{
		if(filePath==null)
			return;
		
		Path directory = Paths.get(uploadDir).toAbsolutePath().normalize();
		
		Path file= Paths.get(filePath).toAbsolutePath().normalize();
		
		if(file.startsWith(directory))
		{
			try {
				Files.deleteIfExists(file);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
