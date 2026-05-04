package com.klef.fsad.exam.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Transport {
 @Id
 private Long transportId;
 private String name;
 private String type;
 private String status;
 private String date;

 public Long getTransportId(){return transportId;}
 public void setTransportId(Long transportId){this.transportId=transportId;}
 public String getName(){return name;}
 public void setName(String name){this.name=name;}
 public String getType(){return type;}
 public void setType(String type){this.type=type;}
 public String getStatus(){return status;}
 public void setStatus(String status){this.status=status;}
 public String getDate(){return date;}
 public void setDate(String date){this.date=date;}
}