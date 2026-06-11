package org.example.users.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "payment")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Pattern(regexp = "^$|^\\d{16}$")
    @NotBlank
    private String creditCard;

    @Pattern(regexp = "^$|^\\d{3}$")
    @NotBlank
    private String amount;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getCreditCard() { return creditCard; }
    public void setCreditCard(String creditCard) {
        this.creditCard = creditCard;
    }

    public String getAmount() {
        return amount;
    }
    public void setAmount(String amount) {
        this.amount = amount;
    }
}
