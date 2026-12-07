
package ma.enset.transferservice.events;

import ma.enset.transferservice.enums.TransferStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferStatusUpdatedEvent {

    private String id;
    private TransferStatus status;
}