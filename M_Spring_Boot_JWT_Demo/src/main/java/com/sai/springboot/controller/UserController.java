package com.sai.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sai.springboot.entity.User;
import com.sai.springboot.model.JWTImpl;
import com.sai.springboot.model.UserLogin;
import com.sai.springboot.services.UsersService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	UsersService usersService;

	@GetMapping("/")
	public List<User> findAllUsers(@RequestParam("token") String token) {

		boolean valid = false;
		JWTImpl jot = new JWTImpl();
		List<User> users;
		try {
			valid = jot.isValidToken(token);

			users = null;

			if (valid == true) {
				users = usersService.findAll();
				System.out.println("token is valid user list is diaplayed");
			} else {
				users = null;
				System.out.println("token is Invalid user list is NOT diaplayed");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw e;
		}

		return users;
	}

	@GetMapping("/{id}")
	public User getUserById(@PathVariable("id") int id, @RequestParam("token") String token) {

		boolean valid = false;
		JWTImpl jot = new JWTImpl();
		valid = jot.isValidToken(token);
		User users = null;

		try {
			if (valid == true) {
				users = usersService.findById(id);

				System.out.println("UN, PWD, token is valid user list is diaplayed");
			} else {
				users = null;
				System.out.println("UN, PWD, token is Invalid user list is NOT diaplayed");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw e;
		}
		return users;

	}

	@PostMapping("/")
	public User saveUser(@RequestBody User user, @RequestParam("token") String token) {
		boolean valid = false;
		JWTImpl jot = new JWTImpl();
		User users = null;
		
		
		try {

			valid = jot.isValidToken(token);
			
			if (valid == true) {
				users = usersService.save(user);

				System.out.println("UN, PWD, token is valid user list is diaplayed");
			} else {
				// users = null;
				System.out.println("UN, PWD, token is Invalid user list is NOT diaplayed");
			}
		} catch (Exception e) {
			// e.printStackTrace();
			// throw new CustomInternalServerErrorException("An unexpected error
			// occurred.");
			throw e;

		}
		return users;

	}

	@PutMapping("/{id}")
	public User updateUser(@RequestBody User user, @PathVariable("id") int id, @RequestParam("token") String token) {

		boolean valid = false;
		JWTImpl jot = new JWTImpl();
		valid = jot.isValidToken(token);
		User users = null;
		User dbUser = usersService.findById(id);

		try {
			if (valid == true) {
				dbUser.setUsername(user.getUsername());
				dbUser.setPassword(user.getPassword());
				users = usersService.save(dbUser);

				System.out.println("UN, PWD, token is valid user list is diaplayed");
			} else {
				users = null;
				System.out.println("UN, PWD, token is Invalid user list is NOT diaplayed");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw e;
		}
		return users;

	}

	@DeleteMapping("/{id}")
	public void deleteUser(@PathVariable("id") int id, @RequestParam("token") String token) {

		boolean valid = false;
		JWTImpl jot = new JWTImpl();
		valid = jot.isValidToken(token);

		try {
			if (valid == true) {
				User dbUser = usersService.findById(id);
				usersService.delete(dbUser);

				System.out.println("UN, PWD, token is valid user list is diaplayed");
			} else {

				System.out.println("UN, PWD, token is Invalid user list is NOT diaplayed");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw e;
		}

	}

	@PostMapping("/login")
	public String loginUser(@RequestBody UserLogin userLogin) {

		String token = "";

		// Validate user credentials from database

		User user = usersService.findByUserName(userLogin.getUsername());

		try {
			if (user.getUsername().equals(userLogin.getUsername())
					&& user.getPassword().equals(userLogin.getPassword())) {

				// Generate User Token

				JWTImpl jot = new JWTImpl();
				token = jot.generateToken(userLogin);

			}

			else {
				token = "Invalid UserName and Password";
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw e;
		}

		return token;
	}

}
