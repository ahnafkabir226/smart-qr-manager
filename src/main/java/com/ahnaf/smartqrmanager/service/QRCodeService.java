package com.ahnaf.smartqrmanager.service;

import com.ahnaf.smartqrmanager.dto.QRCodeResponse;
import com.ahnaf.smartqrmanager.entity.QRCode;
import com.ahnaf.smartqrmanager.entity.User;
import com.ahnaf.smartqrmanager.repository.QRCodeRepository;
import com.ahnaf.smartqrmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class QRCodeService {

    @Autowired
    private QRCodeRepository qrCodeRepository;

    @Autowired
    private UserRepository userRepository;

    public QRCode createQR(String username, String data) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        QRCode qr = new QRCode();
        qr.setData(data);
        qr.setUser(user);
        qr.setCreatedAt(LocalDateTime.now());

        return qrCodeRepository.save(qr);
    }

    public List<QRCodeResponse> getUserQRs(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return user.getQrCodes().stream().map(qr -> {

            String imageUrl = "http://localhost:8080/qr/image/generate?text=" + qr.getData();

            return new QRCodeResponse(
                    qr.getId(),
                    qr.getData(),
                    qr.getCreatedAt(),
                    imageUrl
            );

        }).toList();
    }
}