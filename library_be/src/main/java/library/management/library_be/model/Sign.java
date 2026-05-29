package library.management.library_be.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "sign")

public class Sign {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column( name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

     @Column(name = "role", nullable = false)
    private String role="USER";


}
