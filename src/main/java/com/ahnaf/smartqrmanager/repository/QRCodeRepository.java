package com.ahnaf.smartqrmanager.repository;

import com.ahnaf.smartqrmanager.entity.QRCode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QRCodeRepository extends JpaRepository<QRCode, Integer> {
    
}