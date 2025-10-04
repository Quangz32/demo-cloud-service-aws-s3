package com.example.demo.documentmanagement;

import com.amazonaws.HttpMethod;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.GeneratePresignedUrlRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import java.io.IOException;
import java.net.URL;
import java.util.Date;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class S3Service {

  private final AmazonS3 s3client;

  @Value("${aws.s3.bucket}")
  private String bucketName;

  public S3Service(AmazonS3 s3client) {
    this.s3client = s3client;
  }

  public String uploadFile(MultipartFile file) throws IOException {
//    String fileName = file.getOriginalFilename();
    String[] parts = file.getOriginalFilename().split("\\.");
    String fileName = "documents/" + "doc_" + System.currentTimeMillis() + "."
        + parts[parts.length - 1];
    ObjectMetadata metadata = new ObjectMetadata();
    metadata.setContentLength(file.getSize());
    s3client.putObject(new PutObjectRequest(bucketName, fileName, file.getInputStream(), metadata));
    return "File uploaded successfully: " + fileName;
  }

  public String generatePresignedUrl(String fileName, int expirationInMinutes) {
    // Thời gian hết hạn của URL (ví dụ: 15 phút)
    Date expiration = new Date();
    long expTimeMillis = expiration.getTime();
    System.out.println(expirationInMinutes);
    expTimeMillis += 1000L * 60 * expirationInMinutes;
    expiration.setTime(expTimeMillis);

    GeneratePresignedUrlRequest generatePresignedUrlRequest =
        new GeneratePresignedUrlRequest(bucketName, fileName)
            .withMethod(HttpMethod.GET)
            .withExpiration(expiration);

    URL url = s3client.generatePresignedUrl(generatePresignedUrlRequest);
    return url.toString();
  }
}

