
package ma.enset.beneficiaryservice.command.aggregate;

import ma.enset.beneficiaryservice.command.commands.CreateBeneficiaryCommand;
import ma.enset.beneficiaryservice.events.BeneficiaryCreatedEvent;
import ma.enset.beneficiaryservice.enums.PersonType;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;

    private String nom;
    private String prenom;
    private String rib;
    private PersonType type;

    public BeneficiaryAggregate() {
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {

        if (!isValidRib(command.getRib())) {
            throw new IllegalArgumentException("RIB invalide");
        }

        AggregateLifecycle.apply(
                new BeneficiaryCreatedEvent(
                        command.getId(),
                        command.getNom(),
                        command.getPrenom(),
                        command.getRib(),
                        command.getType()
                )
        );
    }

    private boolean isValidRib(String rib) {

        // Simulation de l'appel à un service REST bancaire.
        // Pour le POC : RIB marocain composé de 24 chiffres.

        return rib != null && rib.matches("\\d{24}");
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {

        this.id = event.getId();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.rib = event.getRib();
        this.type = event.getType();
    }
}
