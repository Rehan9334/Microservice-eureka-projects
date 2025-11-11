package nit.model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransferEvent {

	private Long fromAccountId;
    private Long toAccountId;
    private BigDecimal amount;
    private String status;
}
