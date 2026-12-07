package ma.enset.transferservice.commands.aggregate;

import ma.enset.transferservice.command.commands.CreateTransferCommand;
import ma.enset.transferservice.command.commands.UpdateTransferStatusCommand;
import ma.enset.transferservice.events.TransferCreatedEvent;
import ma.enset.transferservice.events.TransferStatusUpdatedEvent;
import ma.enset.transferservice.enums.TransferStatus;

import lombok.NoArgsConstructor;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@NoArgsConstructor
public class TransferAggregate {

    @AggregateIdentifier
    private String id;

    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private LocalDateTime date;
    private ma.enset.transferservice.enums.TransferType type;
    private TransferStatus status;

    // Solde fictif utilisé pour simuler la vérification
    private static final BigDecimal SIMULATED_BALANCE =
            new BigDecimal("10000");

    // Création d'un virement
    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {

        if (command.getId() == null || command.getId().isBlank()) {
            throw new IllegalArgumentException("ID obligatoire");
        }

        if (command.getBeneficiaryId() == null ||
                command.getBeneficiaryId().isBlank()) {
            throw new IllegalArgumentException("Bénéficiaire obligatoire");
        }

        if (command.getSourceRib() == null ||
                command.getSourceRib().isBlank()) {
            throw new IllegalArgumentException("RIB source obligatoire");
        }

        if (command.getAmount() == null ||
                command.getAmount().compareTo(new BigDecimal("100")) <= 0) {
            throw new IllegalArgumentException(
                    "Le montant doit être supérieur à 100 DH"
            );
        }

        if (command.getType() == null) {
            throw new IllegalArgumentException("Type de virement obligatoire");
        }

        TransferCreatedEvent event = new TransferCreatedEvent(
                command.getId(),
                command.getBeneficiaryId(),
                command.getSourceRib(),
                command.getAmount(),
                command.getDescription(),
                LocalDateTime.now(),
                command.getType(),
                TransferStatus.PENDING
        );

        apply(event);
    }

    // Modification du statut
    @CommandHandler
    public void handle(UpdateTransferStatusCommand command) {

        if (status != TransferStatus.PENDING) {
            throw new IllegalStateException(
                    "Impossible de modifier un virement qui n'est plus PENDING"
            );
        }

        if (command.getStatus() == null ||
                command.getStatus() == TransferStatus.PENDING) {
            throw new IllegalArgumentException("Statut cible invalide");
        }

        TransferStatus newStatus = command.getStatus();

        // Simulation du contrôle du solde
        if (newStatus == TransferStatus.EXECUTED) {

            if (amount.compareTo(SIMULATED_BALANCE) > 0) {
                newStatus = TransferStatus.REJECTED;
            }
        }

        apply(new TransferStatusUpdatedEvent(id, newStatus));
    }

    // Reconstruction de l'état après création
    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {

        this.id = event.getId();
        this.beneficiaryId = event.getBeneficiaryId();
        this.sourceRib = event.getSourceRib();
        this.amount = event.getAmount();
        this.description = event.getDescription();
        this.date = event.getDate();
        this.type = event.getType();
        this.status = event.getStatus();
    }

    // Reconstruction de l'état après modification du statut
    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {

        this.status = event.getStatus();
    }
}