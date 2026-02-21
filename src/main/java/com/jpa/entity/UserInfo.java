package com.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class UserInfo {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   // @Column(name = "userId")
    private Integer userId;

  //  @Column(name = "name")
    private String name;

   // @Column(name = "gender")
    private String gender;

   // @Column(name = "country")
    private String country;

   // @Column(name = "age")
    private Integer age;

}
