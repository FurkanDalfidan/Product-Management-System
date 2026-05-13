package Interface;

import java.time.LocalDate;

public interface Expirable {

    boolean isExpired(LocalDate today);

    LocalDate getExpirationDate();

}
