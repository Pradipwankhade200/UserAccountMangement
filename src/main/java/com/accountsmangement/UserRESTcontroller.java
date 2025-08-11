package com.accountsmangement;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class UserRESTcontroller {

	
	@Autowired
	private UserService service ;
	
	
	@GetMapping("/getdata")
	public String getData() {
		return " I Got Data : ";
	}
	
	// adding the user into database 
	@PostMapping("/saveuser")
	public String saveOperation (UserData user) {
		service.saveUserData(user);
		return " User Save Saccessfully : " ;
	}
	
	
	// getting the list of users
	@GetMapping("/fetchuser")
	public List<UserData> fetchUser () {
		return service.fetchUserList();
	}
	
	
	
	@PutMapping("/updated/{UserId}/")
	public UserData updateUserData (@RequestParam("UserId") Integer UserId, @RequestBody UserData updateduser ) {
		UserData updatedResult = service.updateUser(UserId, updateduser) ;
		return updatedResult;
	}	
	
	
	@PatchMapping ("/partialupdate/{UserId}")
	public UserData partialData (@PathVariable("UserId") Integer UserId, @RequestBody Map<String, Object> updates) {
		
		UserData partialUpdates = service.updatePartialData(UserId, updates);
		
		return partialUpdates;
	}
	
	
	@DeleteMapping("/deleteuser/{UserId}")
	public void deleteUser (@PathVariable("UserId") Integer UserId ) {
		service.deleteUserData(UserId);
	}
	
}
