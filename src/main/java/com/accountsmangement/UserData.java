package com.accountsmangement;


import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


// entity class means creating the structure of the database table


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserData {
	
	@Id
	@Column (name = "UserId")
	private Integer userId;
	
	@Column (name = "UserName")
	private String name;
	
	@Column (name = "UserAddress")
	private String address;
	
	@Column (name = "Email")
	private String email;
	
	@Column (name = "ContactNo")
	private Integer mobileNo; 
	
}
