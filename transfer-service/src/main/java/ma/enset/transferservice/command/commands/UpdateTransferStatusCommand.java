
package ma.enset.transferservice.command.commands;

import ma.enset.transferservice.enums.TransferStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTransferStatusCommand {

    private String id;
    private TransferStatus status;
}