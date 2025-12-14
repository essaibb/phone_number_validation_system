package com.example.phone.entity;
import jakarta.persistence.*; import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data
public class Registration {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private String name;
 private String email;
 @Column(unique=true,length=6)
 private String phone;
 private LocalDateTime createdAt=LocalDateTime.now();
}
