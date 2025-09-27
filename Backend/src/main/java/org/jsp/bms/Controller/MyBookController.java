package org.jsp.bms.Controller;

import java.util.Optional;

import org.jsp.bms.Entity.MyBook;
import org.jsp.bms.Service.MyBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class MyBookController {

	@Autowired
	MyBookService BooKService;
	
	
	  @PostMapping("/AddToMyBooks")
	    public MyBook addToMyBooks(@RequestBody MyBook book) {
	        return BooKService.addToMyBooks(book);
	    }
	
	
	
	
	@GetMapping("/ShowMyBooks")
	public java.util.List<MyBook> ShowMyBook(){
		return BooKService.ShowMyBook();
	}
	
	
	
	@DeleteMapping("/RemoveMyBook/{id}")
	public String RemoveBook(@PathVariable int id) {
		 BooKService.RemoveBook(id);
		return "Deleted Successfully";
	}
	
	@GetMapping("/ShowById/{id}")
	public ResponseEntity<MyBook> ShowById(@PathVariable int id) {
		return BooKService.ShowById(id);
	}
	
	
	
	
	
	
}
