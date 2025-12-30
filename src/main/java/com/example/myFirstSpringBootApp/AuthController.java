package com.example.myFirstSpringBootApp;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/auth/")
public class AuthController {


	@Autowired
	ServiceFor serviceFor;
	
	@Autowired
	RepositoryFor repositoryFor;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	JwtUtil jwtUtil;
	
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
	
	
	
	@PostMapping("register") //ResponseEntity<Details>
	public ResponseEntity<String> registerMethod(@RequestBody Map<String,String> nameAndPassword) throws RuntimeException {

		String userName=nameAndPassword.get("name");
		String password=passwordEncoder.encode(nameAndPassword.get("password"));
		String remarks=nameAndPassword.get("remarks");
		
		if(repositoryFor.findByName(userName).isPresent()) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("User is already present");
			//return new ResponseEntity<>("User is already present",HttpStatus.CONFLICT);
		}
		else {
			 serviceFor.create(Details.builder().name(userName).remarks(remarks).password(password).build());
			 return ResponseEntity.status(HttpStatus.CREATED).body("User created successfully!!! ");

		}		
	}
	
	@PostMapping("login") //ResponseEntity<Details>
	public ResponseEntity<?> loginMethod(@RequestBody Map<String,String> nameAndPassword) throws RuntimeException {

		String userName=nameAndPassword.get("name");
		String password=nameAndPassword.get("password");

		var deatilsOptional = repositoryFor.findByName(userName);
		
		if(deatilsOptional.isEmpty()) {
			//return ResponseEntity.status(HttpStatus.CONFLICT).body("User is already present");
			return new ResponseEntity<>("User is not registered",HttpStatus.UNAUTHORIZED);
		}
		else {
			Details details=deatilsOptional.get();
			if(!passwordEncoder.matches(password, details.getPassword())) {
				return new ResponseEntity<>("Incorrect password!!",HttpStatus.UNAUTHORIZED);
			}
			else {
				String token = jwtUtil.generateToken(userName);
				return ResponseEntity.ok(Map.of("token",token));

			}

		}		
	}
	
}
