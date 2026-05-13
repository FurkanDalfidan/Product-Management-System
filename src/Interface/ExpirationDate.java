package Interface;

import java.time.LocalDate;

public class ExpirationDate {

    private LocalDate date;

    public ExpirationDate(LocalDate date) {
        this.date = date;
    }

    public boolean isExpired(LocalDate today) {
        return today.isAfter(date);
    }
    
     public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return date.toString();
    }
}
