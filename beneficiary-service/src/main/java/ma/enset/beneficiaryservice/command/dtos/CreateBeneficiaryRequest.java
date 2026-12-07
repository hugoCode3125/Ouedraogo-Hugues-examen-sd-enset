package ma.enset.beneficiaryservice.command.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import ma.enset.beneficiaryservice.enums.PersonType;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CreateBeneficiaryRequest {

    private String nom;
    private String prenom;
    private String rib;
    private PersonType type;
}