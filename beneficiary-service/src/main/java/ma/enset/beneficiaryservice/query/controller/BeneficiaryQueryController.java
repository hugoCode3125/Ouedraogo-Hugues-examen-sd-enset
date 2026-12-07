package ma.enset.beneficiaryservice.query.controller;

import lombok.RequiredArgsConstructor;
import ma.enset.beneficiaryservice.query.dto.BeneficiaryResponse;
import ma.enset.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import ma.enset.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<BeneficiaryResponse>> getAllBeneficiaries() {

        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(BeneficiaryResponse.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<BeneficiaryResponse>>
    getBeneficiaryById(@PathVariable String id) {

        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(BeneficiaryResponse.class)
        ).thenApply(result -> {
            if (result == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(result);
        });
    }
}