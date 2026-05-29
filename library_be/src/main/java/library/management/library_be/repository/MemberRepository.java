package library.management.library_be.repository;

import library.management.library_be.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Integer> {
    boolean existsByUserName(String username);

    boolean existsByEmail(String email);
}
