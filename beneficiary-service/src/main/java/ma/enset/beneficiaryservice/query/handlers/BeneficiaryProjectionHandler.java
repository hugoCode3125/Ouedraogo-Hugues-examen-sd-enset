package ma.enset.beneficiaryservice.query.handlers;

import lombok.RequiredArgsConstructor;
import ma.enset.beneficiaryservice.events.BeneficiaryCreatedEvent;
import ma.enset.beneficiaryservice.query.entities.BeneficiaryEntity;
import ma.enset.beneficiaryservice.query.repositories.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BeneficiaryProjectionHandler {

    private final BeneficiaryRepository repository;

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {

        BeneficiaryEntity beneficiary = new BeneficiaryEntity(
                event.getId(),
                event.getNom(),
                event.getPrenom(),
                event.getRib(),
                event.getType()
        );

        repository.save(beneficiary);

        System.out.println("Projection bénéficiaire enregistrée : "
                + event.getId());
    }
}