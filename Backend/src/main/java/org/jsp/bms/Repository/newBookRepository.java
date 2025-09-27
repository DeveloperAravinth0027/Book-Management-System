package org.jsp.bms.Repository;

import org.jsp.bms.Entity.MyBook;
import org.jsp.bms.Entity.NewBookRegister;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface newBookRepository extends JpaRepository<NewBookRegister, Integer> {

	MyBook save(MyBook book);

}
