package com.example.phone.controller;

import com.example.phone.entity.Registration;
import com.example.phone.repository.RegistrationRepository;
import com.example.phone.service.PhoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api") @RequiredArgsConstructor @CrossOrigin
public class PhoneController {

 private final PhoneService service;
 private final RegistrationRepository repo;

 @PostMapping("/phone/validate")
 public ResponseEntity<?> validate(@RequestBody Map<String,String> req){
   String number=req.get("number");
   if(!service.is6(number))
       return ResponseEntity.badRequest().body(Map.of("error","must be 6 digits"));
   return ResponseEntity.ok(Map.of("number",number,"valid",service.valid(number)));
 }

 @PostMapping("/registration")
 public ResponseEntity<?> reg(@RequestBody Registration r){
   if(!service.is6(r.getPhone())) return ResponseEntity.badRequest().body(Map.of("error","must be 6 digits"));
   if(repo.existsByPhone(r.getPhone())) return ResponseEntity.badRequest().body(Map.of("error","duplicate"));
   if(!service.valid(r.getPhone())) return ResponseEntity.unprocessableEntity().body(Map.of("status","denied"));
   repo.save(r);
   return ResponseEntity.status(201).body(Map.of("status","accepted","data",r));
 }

 @GetMapping("/registration/all")
public List<Registration> getAllUsers() {
    return repo.findAll();
}

}
