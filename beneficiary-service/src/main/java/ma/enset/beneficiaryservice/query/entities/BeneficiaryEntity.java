package ma.enset.beneficiaryservice.query.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ma.enset.beneficiaryservice.enums.PersonType;

@Entity
@Table(name = "beneficiaries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BeneficiaryEntity {

    @Id
    private String id;

    private String nom;

    private String prenom;

    private String rib;

    @Enumerated(EnumType.STRING)
    private PersonType type;
}