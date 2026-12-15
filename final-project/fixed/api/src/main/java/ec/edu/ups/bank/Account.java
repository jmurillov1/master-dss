package ec.edu.ups.bank;

import java.math.BigDecimal;

public record Account(long id, String owner, BigDecimal balance) {
}
