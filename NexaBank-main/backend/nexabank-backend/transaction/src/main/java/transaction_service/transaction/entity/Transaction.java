package transaction_service.transaction.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long fromAccount;
    private Long toAccount;
    private Double amount;
    private String status;
    private LocalDateTime createdAt;

    public Long getId()                          { return id; }
    public void setId(Long id)                   { this.id = id; }

    public Long getFromAccount()                 { return fromAccount; }
    public void setFromAccount(Long fromAccount) { this.fromAccount = fromAccount; }

    public Long getToAccount()                   { return toAccount; }
    public void setToAccount(Long toAccount)     { this.toAccount = toAccount; }

    public Double getAmount()                    { return amount; }
    public void setAmount(Double amount)         { this.amount = amount; }

    public String getStatus()                    { return status; }
    public void setStatus(String status)         { this.status = status; }

    public LocalDateTime getCreatedAt()                  { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt)    { this.createdAt = createdAt; }
}
