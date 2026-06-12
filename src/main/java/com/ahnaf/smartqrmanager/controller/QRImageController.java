package com.ahnaf.smartqrmanager.controller;

import com.ahnaf.smartqrmanager.service.QRImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/qr/image")
public class QRImageController {

    @Autowired
    private QRImageService qrImageService;

    @GetMapping(value = "/generate", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> generate(@RequestParam String text) {

        byte[] image = qrImageService.generateQRImage(text);

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(image);
    }

    @GetMapping("/download")
    public ResponseEntity<byte[]> downloadQR(@RequestParam String text) {

    byte[] image = qrImageService.generateQRImage(text);

    return ResponseEntity.ok()
            .header("Content-Disposition", "attachment; filename=qr.png")
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(image);
}


}