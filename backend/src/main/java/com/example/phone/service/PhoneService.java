package com.example.phone.service;
import org.springframework.stereotype.Service;

@Service
public class PhoneService {
 public boolean is6(String n){return n!=null && n.matches("\\d{6}");}
 public boolean hasNonZero(String n){return n.chars().anyMatch(c->c!='0');}
 public boolean sumFirstLast(String n){
  int a1=n.charAt(0)-'0',a2=n.charAt(1)-'0',a3=n.charAt(2)-'0';
  int a4=n.charAt(3)-'0',a5=n.charAt(4)-'0',a6=n.charAt(5)-'0';
  return a1+a2+a3==a4+a5+a6;
 }
 public boolean sumOddEven(String n){
  int a1=n.charAt(0)-'0',a3=n.charAt(2)-'0',a5=n.charAt(4)-'0';
  int a2=n.charAt(1)-'0',a4=n.charAt(3)-'0',a6=n.charAt(5)-'0';
  return a1+a3+a5==a2+a4+a6;
 }
 public boolean valid(String n){
  return is6(n)&&hasNonZero(n)&&sumFirstLast(n)&&sumOddEven(n);
 }
}
