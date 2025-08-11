package com.accountsmangement;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserService {

	@Autowired
	private UserJpaRepository repo;
	
	// Saving the data / creating the data 
	public void saveUserData ( UserData userdata ) {
		repo.save(userdata);		
	}
	
	
	// fetching the data from database  // read operation
	public List<UserData> fetchUserList () {
		return (List<UserData>) repo.findAll();
	}
	
	
	
	// Updating the user based on UserId 
	public UserData updateUser (Integer userId , UserData updatedUser) {
		 
		UserData existingUser = repo.findById(userId)
				.orElseThrow(() -> new RuntimeException("User Not Found "));
		
		// updating the fields of user.
		existingUser.setAddress(updatedUser.getAddress());
		existingUser.setEmail(updatedUser.getEmail());
		existingUser.setMobileNo(updatedUser.getMobileNo());
		existingUser.setName(updatedUser.getName());
		existingUser.setUserId(updatedUser.getUserId());
		
		
		return repo.save(existingUser);
		
	}
	

	
	public UserData updatePartialData ( Integer UserId, Map<String, Object> updates) {
		
		UserData userdata = repo.findById(UserId).orElseThrow(() -> new RuntimeException("User Not Found "));
		
		if ( updates.containsKey("email")) {
			userdata.setEmail((String)  updates.get("email"));
		}
		
		if ( updates.containsKey("address")) {
			userdata.setAddress((String)  updates.get("address"));
		}
		
		if ( updates.containsKey("name")) {
			userdata.setName((String)  updates.get("name"));
		}
	
		return repo.save(userdata);
		
	}
	
	
	public String deleteUserData (Integer UserId) {
//		if ( !repo.existsById(UserId)) {
//			throw new RuntimeException("User Not Found With This Id : " + UserId );
//		}
//		repo.deleteById(UserId);
		
		if (repo.existsById(UserId)) {
			repo.deleteById(UserId);
			return " User Deleted Successfully ";
		} else {
			return " User Not Found With This Id : " + UserId ;
		}
	}
	
}
