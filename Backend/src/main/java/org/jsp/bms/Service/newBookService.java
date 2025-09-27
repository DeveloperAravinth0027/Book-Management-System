package org.jsp.bms.Service;


import java.util.List;

import org.jsp.bms.Entity.MyBook;
import org.jsp.bms.Entity.NewBookRegister;
import org.jsp.bms.Repository.newBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class newBookService {
	
	@Autowired
	newBookRepository repo;

	public NewBookRegister addBook(NewBookRegister n) {
		
		return repo.save(n);
	}

	public List<NewBookRegister> showall() {
		
		return repo.findAll();
	}

	public String deliteById(int id) {
		
		repo.deleteById(id);
		return "Delited Successfully";
	}



	public NewBookRegister Update(NewBookRegister updateBook) {

		return repo.save(updateBook);
	}
	
	

	  public MyBook addToMyBooks(MyBook book) {
	        book.setId(0); // ensure auto-generated ID
	        return repo.save(book);
	    }

	  public NewBookRegister update(NewBookRegister book) {
		// TODO Auto-generated method stub
		return  repo.save(book);
	  }
	

}
