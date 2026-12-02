package com.rabtech.hospital.entity;
import jakarta.persistence.*;import jakarta.validation.constraints.*;
@Entity @Table(name="patients")
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name; @Min(0) @Max(120) private int age;
 @NotBlank private String phone; @Email private String email;
 public Patient(){}
 public Long getId(){return id;} public String getName(){return name;} public int getAge(){return age;} public String getPhone(){return phone;} public String getEmail(){return email;}
 public void setName(String v){name=v;} public void setAge(int v){age=v;} public void setPhone(String v){phone=v;} public void setEmail(String v){email=v;}
}
