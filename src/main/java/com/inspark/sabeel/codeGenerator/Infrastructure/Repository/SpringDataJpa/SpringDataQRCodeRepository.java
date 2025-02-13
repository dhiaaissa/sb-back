package com.inspark.sabeel.codeGenerator.Infrastructure.Repository.SpringDataJpa;


import com.inspark.sabeel.codeGenerator.Infrastructure.Entity.QRCodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;



public interface SpringDataQRCodeRepository extends JpaRepository<QRCodeEntity, Long> {

}

