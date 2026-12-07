package ma.enset.transferservice.query.handlers;

import ma.enset.transferservice.query.dto.TransferResponse;
import ma.enset.transferservice.query.entities.TransferEntity;
import ma.enset.transferservice.query.queries.GetAllTransfersQuery;
import ma.enset.transferservice.query.queries.GetTransferByIdQuery;
import ma.enset.transferservice.query.repositories.TransferRepository;

import lombok.RequiredArgsConstructor;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TransferQueryHandler {

    private final TransferRepository transferRepository;

    // Récupérer tous les virements
    @QueryHandler
    public List<TransferResponse> handle(GetAllTransfersQuery query) {

        return transferRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Récupérer un virement par son ID
    @QueryHandler
    public TransferResponse handle(GetTransferByIdQuery query) {

        return transferRepository.findById(query.getId())
                .map(this::toResponse)
                .orElse(null);
    }

    // Conversion Entity -> DTO
    private TransferResponse toResponse(TransferEntity entity) {

        return new TransferResponse(
                entity.getId(),
                entity.getBeneficiaryId(),
                entity.getSourceRib(),
                entity.getAmount(),
                entity.getDescription(),
                entity.getDate(),
                entity.getType(),
                entity.getStatus()
        );
    }
}