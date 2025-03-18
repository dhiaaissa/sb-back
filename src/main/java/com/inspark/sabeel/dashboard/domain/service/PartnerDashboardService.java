package com.inspark.sabeel.dashboard.domain.service;

import com.inspark.sabeel.partners.infrastructure.repository.PartnerRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PartnerDashboardService {

    private final PartnerRepository partnerRepository;

    public Long getPartnersCount() {
        return partnerRepository.count();
    }

    public List<Object[]> getPartnersByType() {
        return partnerRepository.countByType();
    }
}
