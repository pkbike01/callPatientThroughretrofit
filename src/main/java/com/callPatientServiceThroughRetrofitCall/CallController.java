package com.callPatientServiceThroughRetrofitCall;


import com.google.cloud.storage.BlobInfo;
import java.io.InputStream;
import java.net.FileNameMap;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Date;
//import java.net.http.HttpResponse;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.google.auth.oauth2.ServiceAccountCredentials;
import com.google.cloud.storage.Storage;
//import retrofit2.Call;
//import retrofit2.Response;
//import retrofit2.http.GET;
import com.google.cloud.storage.StorageOptions;

@RestController
public class CallController {
	
	
//	@Autowired
	
	
	@Value("${service_account}")
	String serviceAccount;
	

	
	Logger logger = LoggerFactory.getLogger(CallController.class);
	
	@GetMapping("/pat")
	public ResponseEntity<?> patientsList(){
		try {
			List<Patient> pat = RetrofitCall.executeSavePatient();
			List.of(4,5);
			return new ResponseEntity<>(pat,HttpStatus.ACCEPTED);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<>("error in call!!!",HttpStatus.OK);
	}
	
	
	
	public Storage connectToGoogleStorage() {
		
		Storage st = null;
		
		
		try {
			
			InputStream stream = CallPatientServiceThroughRetrofitCallApplication.class
					.getClassLoader().getResourceAsStream(serviceAccount);	
			
			st  = (Storage) StorageOptions.newBuilder().setCredentials(ServiceAccountCredentials.fromStream(stream))
					.build().getService();
			
			//another way by using environment variable (taking default)
			
//			st = StorageOptions.getDefaultInstance().getService();
			
			
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		
		
		return st;
	}
	
	String bucketName;
	
	
	String fileName;
	public byte[] getDocument() {
		byte[] content = null;
		try {
			Storage st = connectToGoogleStorage();
			
			
			content = st.readAllBytes(bucketName, fileName);
			
			
		}catch(Exception e) {
			
			e.printStackTrace();
			
		}
		
		
		return content;
	}
	
	public String saveDocumentToGCP(String tenantid,String patientid,String fileType,MultipartFile multipartFile) {
		
		try {
			
			String folder = null;
			
			
			String timestamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
			
			
			String orginalFileName = multipartFile.getOriginalFilename();
			
			
			String fileExtension = "";
			
			int lastDotIndex = orginalFileName.lastIndexOf(".");
			
			if(lastDotIndex>=0) {
				fileExtension = orginalFileName.substring(lastDotIndex);
			}
			
			String newFileName = orginalFileName.substring(0,lastDotIndex)+"_"+timestamp+fileExtension;
			
			
			folder = tenantid+"/"+patientid+"/"+fileType+"/"+newFileName;
			
			
			FileNameMap fileNameMap = URLConnection.getFileNameMap();
			
			String mimeType = fileNameMap.getContentTypeFor(multipartFile.getOriginalFilename());
			
			
			Storage storage = StorageOptions.getDefaultInstance().getService();
			
			
			
//			InputStream targetStream =
			
			
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
		return null;
		
		
	}
	
	

//	import com.google.cloud.storage.Storage;
//	import com.google.cloud.storage.StorageOptions;
//	import org.springframework.web.multipart.MultipartFile;
//
//	import java.io.InputStream;
//	import java.net.FileNameMap;
//	import java.net.URLConnection;
//	import java.text.SimpleDateFormat;
//	import java.util.Date;

	public String saveDocumentToGCPv1(String tenantid,
	                                String patientid,
	                                String fileType,
	                                MultipartFile multipartFile) {

	    try {

	        String timestamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

	        String originalFileName = multipartFile.getOriginalFilename();

	        String fileExtension = "";
	        int lastDotIndex = originalFileName.lastIndexOf(".");
	        if (lastDotIndex >= 0) {
	            fileExtension = originalFileName.substring(lastDotIndex);
	        }

	        String newFileName =
	                originalFileName.substring(0, lastDotIndex) + "_" + timestamp + fileExtension;

	        // GCP object path
	        String objectPath =
	                tenantid + "/" + patientid + "/" + fileType + "/" + newFileName;

	        // Detect MIME type
	        FileNameMap fileNameMap = URLConnection.getFileNameMap();
	        String mimeType = fileNameMap.getContentTypeFor(originalFileName);
	        if (mimeType == null) {
	            mimeType = "application/octet-stream";
	        }

	        Storage storage = StorageOptions.getDefaultInstance().getService();

	        InputStream inputStream = multipartFile.getInputStream();

	        BlobInfo blobInfo = BlobInfo.newBuilder("YOUR_BUCKET_NAME", objectPath)
	                .setContentType(mimeType)
	                .build();

	        storage.create(blobInfo, inputStream);

	        // return stored file path or name
	        return objectPath;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}

}
