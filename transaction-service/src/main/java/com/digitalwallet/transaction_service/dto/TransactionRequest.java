package com.digitalwallet.transaction_service.dto;

public class TransactionRequest {
    private Long senderId;
    private Long receiverId;
    private Double amount;

    public TransactionRequest(){
        //default constructor
    }

    public TransactionRequest(Long senderId, Long receiverId, Double amount){
        this.senderId=senderId;
        this.receiverId=receiverId;
        this.amount=amount;
    }

    public Long getSenderId(){
        return senderId;
    }
    public void setSenderName(Long senderId){
        this.senderId=senderId;

    }
    public Long getReceiverId(){
    return receiverId;
    }
    public void setReceiverId(Long receiverId){
        this.receiverId=receiverId;
    }
    public Double getAmount(){
        return amount;
    }

}


