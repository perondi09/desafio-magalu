package perondi.magalums.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "statusdb")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Status {

    @Id
    private long status_id;

    private String status;

    @Enumerated(EnumType.STRING)
    private StatusType type;
}
