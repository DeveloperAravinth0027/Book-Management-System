package org.jsp.bms.Service;

import java.util.Optional;

import org.jsp.bms.Entity.NewUser;
import org.jsp.bms.Repository.NewUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NewUserService {

	@Autowired
	NewUserRepository UserRepository;

	public NewUser saveUser(NewUser n) {
		
		return UserRepository.save(n);
	}

	  public Optional<NewUser> login(String email, String password) {
	        Optional<NewUser> userOpt = UserRepository.findByEmail(email);
	        if (userOpt.isPresent()) {
	            NewUser user = userOpt.get();
	            if (user.getPassword().equals(password)) {  // Plain check
	                return Optional.of(user);
	            }
	        }
	        return Optional.empty();
	    }

	
}
