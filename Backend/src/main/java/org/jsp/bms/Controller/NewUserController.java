package org.jsp.bms.Controller;

import java.util.Map;

import org.jsp.bms.Entity.NewUser;
import org.jsp.bms.Service.NewUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.RequestMethod;

@RestController
@RequestMapping("/users")
@CrossOrigin(
	    origins = "http://127.0.0.1:5501", 
	    allowedHeaders = "*", 
	    methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS}
	)
public class NewUserController {

	
	@Autowired
	NewUserService userService;
	
	@PostMapping("/saveUser")
	public NewUser saveUser(@RequestBody NewUser n) {
		return userService.saveUser(n);
	}
	
	
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        return userService.login(email, password)
                .map(user -> ResponseEntity.ok(Map.of("message", "Login successful", "user", user)))
                .orElseGet(() -> ResponseEntity.status(401).body(Map.of("error", "Invalid credentials")));
    }
}
	
	

