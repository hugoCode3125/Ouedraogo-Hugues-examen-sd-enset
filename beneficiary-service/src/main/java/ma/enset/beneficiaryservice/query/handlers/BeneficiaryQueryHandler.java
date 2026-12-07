package ma.enset.beneficiaryservice.query.handlers;

import lombok.RequiredArgsConstructor;
import ma.enset.beneficiaryservice.query.dto.BeneficiaryResponse;
import ma.enset.beneficiaryservice.query.entities.BeneficiaryEntity;
import ma.enset.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import ma.enset.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import ma.enset.beneficiaryservice.query.repositories.BeneficiaryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BeneficiaryQueryHandler {

    private final BeneficiaryRepository repository;

    @QueryHandler
    public List<BeneficiaryResponse> on(GetAllBeneficiariesQuery query) {

        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @QueryHandler
    public BeneficiaryResponse on(GetBeneficiaryByIdQuery query) {

        return repository.findById(query.getId())
                .map(this::toResponse)
                .orElse(null);
    }

    private BeneficiaryResponse toResponse(BeneficiaryEntity entity) {

        return new BeneficiaryResponse(
                entity.getId(),
                entity.getNom(),
                entity.getPrenom(),
                entity.getRib(),
                entity.getType()
        );
    }
}