package library.management.library_be.service;

import library.management.library_be.model.Member;
import library.management.library_be.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MemberService {
    @Autowired
    private MemberRepository memberRepository;

    public Member registerUser(Member user) {
        return memberRepository.save(user);
    }
    public List<Member> getAllUsers() {
        return memberRepository.findAll();
    }
    public void deleteMember(Integer id){
     memberRepository.deleteById(id);
    }

}
