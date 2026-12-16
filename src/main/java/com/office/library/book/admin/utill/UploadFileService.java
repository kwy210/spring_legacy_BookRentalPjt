package com.office.library.book.admin.utill;

import java.io.File;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileService {

	final private String CLASS_NAME = "[UploadFileService]";
	
	public String upload(MultipartFile file) {
		System.out.println(CLASS_NAME.concat("upload()"));
		
		boolean result = false;
		
		// abc.jpg
		
		// File 저장 uuid 구조 
		
	String fileOrName = file.getOriginalFilename();  // abc.jpg
		
	String filExtension =
			fileOrName.substring(fileOrName.lastIndexOf("."),fileOrName.length());	// .jpg
	
	String uploadDir = "c:\\library\\upload\\";
	
	UUID uuid = UUID.randomUUID();    // 랜덤이름 만들어줌 예) as3f2da-12asdw-f23gha3-hae43
	String uniqueName = uuid.toString().replaceAll("-", ""); //asda12asdwf23gha3hae43 - 를 빼서 만듬
	
	File saveFile = new File(uploadDir + uniqueName + filExtension);  
	
	// 없으면 만들어라 는 명령어
	
	if (!saveFile.exists()) {
		saveFile.mkdirs();
	}
	
	try {
		file.transferTo(saveFile);
		result = true;
		
	} catch (Exception e) {
		e.printStackTrace();
		
	}
	
	if (result) {
		System.out.println(CLASS_NAME.concat("FILE UPLOAD SUCCSESS!!!"));
		return uniqueName + filExtension;
		
	}else {
		System.out.println(CLASS_NAME.concat("FILE UPLOAD FAIL!!!"));
		return null;
	}
		
	
	
  }
	
}
