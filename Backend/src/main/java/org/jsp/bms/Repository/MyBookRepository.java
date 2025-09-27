package org.jsp.bms.Repository;

import java.util.Optional;

import org.jsp.bms.Entity.MyBook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MyBookRepository extends JpaRepository<MyBook, Integer> {


}
