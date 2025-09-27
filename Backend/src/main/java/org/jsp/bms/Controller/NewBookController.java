package org.jsp.bms.Controller;

import java.util.List;

import org.jsp.bms.Entity.MyBook;
import org.jsp.bms.Entity.NewBookRegister;
import org.jsp.bms.Service.newBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*")
@RestController
public class NewBookController {
	
	@Autowired
	newBookService service;
	
	
	@PostMapping("/register")
	public NewBookRegister addBook(@RequestBody NewBookRegister n) {
		return service.addBook(n);
	}
	
	
	@GetMapping("/Show")
	public List<NewBookRegister> showall()
	{
		return service.showall();
	}

	
	
	@DeleteMapping("/Deletedata/{id}")
	public String deliteById(@PathVariable int id) {
		
		return service.deliteById(id);
	}
	
	
	
	@PutMapping("/Update")
	public NewBookRegister update(@RequestBody NewBookRegister book) {
	    return service.update(book);
	}
	
	
	

	
	
}
