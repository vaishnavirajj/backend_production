package com.digitalwallet.transaction_service.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name= "transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="senderId" , nullable = false)
    private Long senderId;
    @Column(name="receiverId", nullable = false)
    private Long receiverId;

    @Column(nullable = false)
    @Positive(message="Amount must be positive")
    private Double amount;


    @Column(nullable = false)
    private LocalDateTime timeStamp;

    @Column(nullable=false)
    private String status;

    //Default Constructor
    public Transaction(){

    }
    //All arg constructor
    public Transaction(Long senderId , Long receiverId, Double amount , LocalDateTime timeStamp, String status){
        this.senderId=senderId;
        this.receiverId=receiverId;
        this.amount=amount;
        this.timeStamp=timeStamp;
        this.status=status;
    }

    public Long getSenderId() {
        return senderId;
    }

    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public @Positive(message = "Amount must be positive") Double getAmount() {
        return amount;
    }

    public void setAmount(@Positive(message = "Amount must be positive") Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(Long receiverId) {
        this.receiverId = receiverId;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    //Lifecycle callback to set default values before persist
    @PrePersist
    public void prePersist(){
        if(timeStamp==null){
            timeStamp=LocalDateTime.now();
        }
        if(status==null){
            status="PENDING";
        }
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", senderId='" + senderId + '\'' +
                ", receiverId='" + receiverId + '\'' +
                ", amount=" + amount +
                ", timeStamp=" + timeStamp +
                ", status='" + status + '\'' +
                '}';
    }


}
