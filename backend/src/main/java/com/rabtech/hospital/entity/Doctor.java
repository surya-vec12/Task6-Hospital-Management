package com.rabtech.hospital.entity;
import jakarta.persistence.*;import jakarta.validation.constraints.NotBlank;
@Entity @Table(name="doctors")
public class Doctor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name; @NotBlank private String specialization;
 public Doctor(){}
 public Long getId(){return id;} public String getName(){return name;} public String getSpecialization(){return specialization;}
 public void setName(String v){name=v;} public void setSpecialization(String v){specialization=v;}
}
