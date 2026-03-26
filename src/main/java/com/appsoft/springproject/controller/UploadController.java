package com.appsoft.springproject.controller;

import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class UploadController {

	private static final String SRC_MAIN_RESOURCES_STATIC_IMAGES = "src/main/resources/static/images/";

	@GetMapping("/upload")
	public String getUpload() {
		
		return "UploadForm";
	}
	
	@PostMapping("/upload")
	public String postUpload(@RequestParam("image") MultipartFile image,Model model) {
		
		if(!image.isEmpty()) {
			try {
				Files.copy(image.getInputStream(), Path.of(SRC_MAIN_RESOURCES_STATIC_IMAGES+image.getOriginalFilename()),StandardCopyOption.REPLACE_EXISTING);
			     model.addAttribute("message","success");
			      return "UploadForm";
			}catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		model.addAttribute("message","failed");
		return "UploadForm";
	}
	
}
