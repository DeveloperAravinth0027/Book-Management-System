package org.jsp.bms.Service;

import java.util.Optional;

import org.jsp.bms.Entity.MyBook;
import org.jsp.bms.Repository.MyBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class MyBookService {
 
	@Autowired
	 MyBookRepository bookRepository;

	public MyBook addBook(MyBook b) {
		
		return bookRepository.save(b);
	}

	public java.util.List<MyBook> ShowMyBook() {
	
		return  bookRepository.findAll() ;
	}

	
	public String RemoveBook(int id) {
		 bookRepository.deleteById(id);
	   return "Deleted Succeffully";
	}

	public ResponseEntity<MyBook> ShowById(int id) {
		
		return  bookRepository.findById(id) 
				  .map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
	} 
	
	
	 public MyBook addToMyBooks(MyBook book) {
	        if (bookRepository.existsById(book.getId())) {
	            return bookRepository.findById(book.getId()).get(); // ✅ return existing book
	        }
	        return bookRepository.save(book); // ✅ save only if not exists
	    }
}
