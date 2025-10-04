package com.example.demo.documentmanagement;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "http://localhost:3000")
public class FileController {

  private final S3Service s3Service;

  public FileController(S3Service s3Service) {
    this.s3Service = s3Service;
  }

  @PostMapping("/upload")
  public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
    //Check permission
    //...

    System.out.println("--let go upload");
    try {
      String result = s3Service.uploadFile(file);
      return ResponseEntity.ok(result);
    } catch (Exception e) {
      return ResponseEntity.status(500).body("Failed to upload file: " + e.getMessage());
    }
  }


  @GetMapping("/presign")
  public ResponseEntity<String> getPresignedUrl(@RequestParam("file") String fileName) {
    System.out.println(fileName);
    try {
      //Check permission
      //...

      final int EXP_IN_MINUTES = 10;
      String url = s3Service.generatePresignedUrl(fileName, EXP_IN_MINUTES);
      return ResponseEntity.ok(url);
    } catch (Exception e) {
      return ResponseEntity.status(500).body("Error generating presigned URL: " + e.getMessage());
    }
  }
}
