package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
  @Value("${cloud.aws.credentials.access-key}")
  private String awsAccessKeyId;

  @GetMapping("/hello")
  public String sayHello() {
    System.out.println("hello");
    System.out.println("access-key: "+awsAccessKeyId);
    return "Hello";
  }

}
