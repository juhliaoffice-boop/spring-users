package org.example.users.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Pattern(regexp = "^$|^\\d{16}$", message = "Credit card number must contain 16 digits only")
    @NotBlank
    private String creditCard;

    //    @Pattern(regexp = "^$|^\\d{3}$", message = "Amount must contain 3 digits only")
    @Min(value = 100, message = "Amount must contain 3 digits only")
    @Max(value = 999, message = "Amount must contain 3 digits only")
    @NotNull
    private int amount;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCreditCard() {
        return creditCard;
    }

    public void setCreditCard(String creditCard) {
        this.creditCard = creditCard;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
