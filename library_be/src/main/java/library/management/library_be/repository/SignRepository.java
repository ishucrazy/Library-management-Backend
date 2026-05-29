package library.management.library_be.repository;

import library.management.library_be.model.Sign;
import org.springframework.data.jpa.repository.JpaRepository;


public interface SignRepository extends JpaRepository<Sign, Long> {
    
    Sign findByUsername(String username);

}
