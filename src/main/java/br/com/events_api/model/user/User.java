package br.com.events_api.model.user;

import br.com.events_api.model.subscription.Subscription;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "userId")

@Entity(name = "user")
@Table(name = "tbl_user", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "name")
    private String name;

    @Column(name = "email", unique = true)
    private String email;

    public User(UserDTO userDTO) {
        this.name = userDTO.name();
        this.email = userDTO.email();
    }

}
