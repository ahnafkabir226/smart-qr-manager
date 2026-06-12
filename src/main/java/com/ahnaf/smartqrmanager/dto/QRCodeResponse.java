package com.ahnaf.smartqrmanager.dto;

import java.time.LocalDateTime;

public class QRCodeResponse {

    private int id;
    private String data;
    private LocalDateTime createdAt;
    private String qrImageUrl;

    public QRCodeResponse(int id, String data, LocalDateTime createdAt, String qrImageUrl) {
        this.id = id;
        this.data = data;
        this.createdAt = createdAt;
        this.qrImageUrl = qrImageUrl;
    }

    public int getId() { return id; }
    public String getData() { return data; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getQrImageUrl() { return qrImageUrl; }
}