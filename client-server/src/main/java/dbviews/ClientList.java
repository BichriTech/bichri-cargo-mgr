package dbviews;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.Immutable;


@Entity
@Immutable
@Getter
@Table(name = "client_list")
public class ClientList {
    @Id
    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
}
