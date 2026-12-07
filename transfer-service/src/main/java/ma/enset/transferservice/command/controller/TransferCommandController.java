package ma.enset.transferservice.commands.controllers;

import ma.enset.transferservice.command.commands.CreateTransferCommand;
import ma.enset.transferservice.command.commands.UpdateTransferStatusCommand;
import ma.enset.transferservice.enums.TransferStatus;
import ma.enset.transferservice.enums.TransferType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/transfers")
public class TransferCommandController {

    private final CommandGateway commandGateway;

    public TransferCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    // Créer un virement
    @PostMapping
    public ResponseEntity<?> createTransfer(
            @RequestBody CreateTransferRequest request) {

        String id = UUID.randomUUID().toString();

        CreateTransferCommand command = new CreateTransferCommand(
                id,
                request.getBeneficiaryId(),
                request.getSourceRib(),
                request.getAmount(),
                request.getDescription(),
                request.getType()
        );

        commandGateway.sendAndWait(command);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of(
                        "message", "Virement créé avec succès",
                        "id", id,
                        "status", "PENDING"
                ));
    }

    // Modifier le statut d'un virement
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable String id,
            @RequestParam TransferStatus status) {

        UpdateTransferStatusCommand command =
                new UpdateTransferStatusCommand(id, status);

        commandGateway.sendAndWait(command);

        return ResponseEntity.ok(
                Map.of("message", "Statut du virement traité")
        );
    }

    // DTO de création
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CreateTransferRequest {

        private String beneficiaryId;
        private String sourceRib;
        private BigDecimal amount;
        private String description;
        private TransferType type;
    }
}