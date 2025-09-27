package org.jsp.bms.Repository;


import java.util.Optional;

import org.jsp.bms.Entity.NewUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NewUserRepository extends JpaRepository<NewUser, String> {

	Optional<NewUser> findByEmail(String email);
	

}
