
package ma.enset.transferservice.events;

import ma.enset.transferservice.enums.TransferType;
import ma.enset.transferservice.enums.TransferStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferCreatedEvent {

    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private LocalDateTime date;
    private TransferType type;
    private TransferStatus status;
}