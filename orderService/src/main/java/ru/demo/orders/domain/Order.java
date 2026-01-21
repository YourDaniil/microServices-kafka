package ru.demo.orders.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class Order {
    private UUID orderId;
    private BigDecimal amount;
    private String currency;
    private Long userId;
    private Instant createdAt;
    private Boolean isSuccess;
    private String failReason;
    private Instant processedAt;

    public Order() {
    }

    public Order(UUID orderId, BigDecimal amount,
                 String currency, Long userId,
                 Instant createdAt, Boolean isSuccess,
                 String failReason, Instant processedAt) {
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
        this.userId = userId;
        this.createdAt = createdAt;
        this.isSuccess = isSuccess;
        this.failReason = failReason;
        this.processedAt = processedAt;
    }

    @Id
    @Column(name = "orderId")
    public UUID getOrderId() {
        return orderId;
    }

    public void setOrderId(UUID orderId) {
        this.orderId = orderId;
    }

    @Column(name = "amount", nullable = false)
    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    @Column(name = "currency", nullable = false)
    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    @Column(name = "userId", nullable = false)
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Column(name = "createdAt", nullable = false)
    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Column(name = "isSuccess")
    public Boolean isSuccess() {
        return isSuccess;
    }

    public void setSuccess(Boolean success) {
        isSuccess = success;
    }

    @Column(name = "failReason")
    public String getFailReason() {
        return failReason;
    }

    public void setFailReason(String failReason) {
        this.failReason = failReason;
    }

    @Column(name = "processedAt")
    public Instant getProcessedAt() {
        return processedAt;
    }

    public void setProcessedAt(Instant processedAt) {
        this.processedAt = processedAt;
    }
}
