package ma.enset.transferservice.query.handlers;

import ma.enset.transferservice.events.TransferCreatedEvent;
import ma.enset.transferservice.events.TransferStatusUpdatedEvent;
import ma.enset.transferservice.query.entities.TransferEntity;
import ma.enset.transferservice.query.repositories.TransferRepository;

import lombok.RequiredArgsConstructor;

import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransferProjectionHandler {

    private final TransferRepository transferRepository;

    // Projection après création d'un virement
    @EventHandler
    public void on(TransferCreatedEvent event) {

        TransferEntity transfer = new TransferEntity(
                event.getId(),
                event.getBeneficiaryId(),
                event.getSourceRib(),
                event.getAmount(),
                event.getDescription(),
                event.getDate(),
                event.getType(),
                event.getStatus()
        );

        transferRepository.save(transfer);
    }

    // Projection après modification du statut
    @EventHandler
    public void on(TransferStatusUpdatedEvent event) {

        transferRepository.findById(event.getId())
                .ifPresent(transfer -> {
                    transfer.setStatus(event.getStatus());
                    transferRepository.save(transfer);
                });
    }
}