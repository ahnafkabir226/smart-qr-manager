package com.ahnaf.smartqrmanager.controller;

import com.ahnaf.smartqrmanager.dto.QRCodeResponse;
import com.ahnaf.smartqrmanager.entity.QRCode;
import com.ahnaf.smartqrmanager.service.QRCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/qr")
public class QRCodeController {

    @Autowired
    private QRCodeService qrCodeService;

    @PostMapping("/create")
    public QRCode create(@RequestBody String data,
                         Authentication authentication) {

        String username = authentication.getName();
        return qrCodeService.createQR(username, data);
    }

    @GetMapping("/my")
    public List<QRCodeResponse> getMyQRs(Authentication authentication) {

        String username = authentication.getName();
        return qrCodeService.getUserQRs(username);
    }
}