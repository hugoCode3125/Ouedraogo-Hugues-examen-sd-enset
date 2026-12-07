
package ma.enset.transferservice.command.commands;

import ma.enset.transferservice.enums.TransferType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CreateTransferCommand {

    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private TransferType type;
}