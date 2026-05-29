package library.management.library_be.service;

import library.management.library_be.model.Sign;
import library.management.library_be.repository.SignRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;



@Service
public class SignService {

    @Autowired
    private SignRepository signRepository;

    public String signUpUser ( Sign sign) throws Exception {

        if (sign.getUsername() == null ||
            sign.getPassword() == null ||
            sign.getUsername().isEmpty() ||
            sign.getPassword().isEmpty()) {
            throw new Exception("Username and password required");
        }

        if (signRepository.findByUsername(sign.getUsername()) != null) {
            throw new Exception("Username already exists");
        }

    
        sign.setRole("USER");
        signRepository.save(sign);
        return "Successfully signed up";
    }

    public String signInUser ( Sign sign){
        Sign user = signRepository.findByUsername(sign.getUsername());
        if (user == null) {
            return "Invalid username or password";
        }

        if (!sign.getPassword().equals(user.getPassword())) {
            return "Invalid username or password";
        }
        return "Successfully Logged in";
    } 


   

}
