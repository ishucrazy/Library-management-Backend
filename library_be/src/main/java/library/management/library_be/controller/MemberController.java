package library.management.library_be.controller;
import library.management.library_be.model.Member;
import library.management.library_be.service.MemberService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
@CrossOrigin(origins = "http://localhost:5173")

public class MemberController {
    @Autowired
    private MemberService memberService;

    @PostMapping("/register")
    public Member registerUser(@RequestBody Member user) {
        return memberService.registerUser(user);
    }

    @GetMapping
    public List <Member> getAllUsers() {
        return memberService.getAllUsers();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMember(@PathVariable Integer id){
        memberService.deleteMember(id);
        return ResponseEntity.ok("Member deleted");
    }

}
