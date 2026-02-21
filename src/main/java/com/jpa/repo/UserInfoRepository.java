package com.jpa.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

import com.jpa.entity.UserInfo;

public interface UserInfoRepository extends JpaRepository<UserInfo,Integer>{
	// select * from user_info where country=?
	
		public List<UserInfo> findByCountry(String country);

		// select * from user_info where gender=?
		public List<UserInfo> findByGender(String gender);

		// select * from user_info where country=? and gender=?
		public List<UserInfo> findByCountryAndGender(String country, String gender);

		// select * from user_info where age >= 40
		public List<UserInfo> findByAgeGreaterThanEqual(Integer age);

		// select * from user_info where country=? and age >= ?
		public List<UserInfo> findByCountryAndAgeGreaterThanEqual(String country, Integer age);
		//select * from userinfo where age=?
		public List<UserInfo> findByAge(Integer age);

		@Query(value = "select * from userinfo", nativeQuery = true)
		public List<UserInfo> m1();
		
		@Query("From UserInfo")
		public List<UserInfo> m2();		
		
		@Transactional
		@Modifying
		@Query("delete from UserInfo where userId = :userId")
		public void m3(Integer userId);

}
