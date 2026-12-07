package ma.enset.transferservice.query.controllers;

import ma.enset.transferservice.query.dto.TransferResponse;
import ma.enset.transferservice.query.queries.GetAllTransfersQuery;
import ma.enset.transferservice.query.queries.GetTransferByIdQuery;

import lombok.RequiredArgsConstructor;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferQueryController {

    private final QueryGateway queryGateway;

    // GET : récupérer tous les virements
    @GetMapping
    public List<TransferResponse> getAllTransfers() {

        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(TransferResponse.class)
        ).join();
    }

    // GET : récupérer un virement par son ID
    @GetMapping("/{id}")
    public ResponseEntity<TransferResponse> getTransferById(
            @PathVariable String id) {

        TransferResponse response = queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(TransferResponse.class)
        ).join();

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }
}