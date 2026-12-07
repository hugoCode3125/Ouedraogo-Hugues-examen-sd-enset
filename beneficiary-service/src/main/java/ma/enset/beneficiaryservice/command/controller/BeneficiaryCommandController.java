
package ma.enset.beneficiaryservice.command.controller;

import ma.enset.beneficiaryservice.command.commands.CreateBeneficiaryCommand;
import ma.enset.beneficiaryservice.command.dtos.CreateBeneficiaryRequest;

import org.axonframework.commandhandling.gateway.CommandGateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryCommandController {

    private final CommandGateway commandGateway;

    public BeneficiaryCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> createBeneficiary(
             @RequestBody CreateBeneficiaryRequest request) {

        String id = UUID.randomUUID().toString();

        CreateBeneficiaryCommand command =
                new CreateBeneficiaryCommand(
                        id,
                        request.getNom(),
                        request.getPrenom(),
                        request.getRib(),
                        request.getType()
                );

        commandGateway.send(command);

        return ResponseEntity.accepted().body(
                Map.of(
                        "message", "Bénéficiaire créé avec succès",
                        "id", id
                )
        );
    }
}
