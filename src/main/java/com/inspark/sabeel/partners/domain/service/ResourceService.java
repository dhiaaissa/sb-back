package com.inspark.sabeel.partners.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.domain.model.*;
import com.inspark.sabeel.partners.domain.port.input.ResourceUseCases;
import com.inspark.sabeel.partners.domain.port.output.Partners;
import com.inspark.sabeel.partners.domain.port.output.Resources;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@DomainService
@RequiredArgsConstructor
public class ResourceService implements ResourceUseCases {

    private final Resources resources;
    private final Partners partners;

    @Override
    public Resource create(Resource resource, UUID partnerId) {
        Partner partner = partners.findById(partnerId)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.PARTNER_NOT_FOUND));
        resource.setPartner(partner);
        return resources.create(resource);
    }

    @Override
    public Resource update(Resource resource, UUID partnerId) {
        return resources.update(resource);
    }

    @Override
    public void deleteById(UUID resourceId, String type) {
        getById(resourceId, type);
        resources.deleteById(resourceId, type);
    }

    @Override
    public void deleteAll() {
        resources.deleteAll();
    }

    @Override
    public Resource getById(UUID id, String type) {
        return resources
                .getById(id, type)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND));
    }

    @Override
    public List<Resource> getAllByType(String type) {
        return resources.getAllByType(type);
    }

    @Override
    public Map<String, List<Resource>> getAllByTypeGrouped() {
        return resources.getAllByTypeGrouped();
    }

    @Override
    public Page<SocialSupport> findAllSocialSupportPaginated(String search, Pageable pageable, SocialSupportType type) {
        return resources.findAllSocialSupportPaginated(search, pageable, type);
    }

    @Override
    public Page<FinancialSupport> findAllFinancialSupportPaginated(String search, Pageable pageable) {
        return resources.findAllFinancialSupportPaginated(search, pageable);
    }

    @Override
    public Page<PsychologicalSupport> findAllPsychologicalSupportPaginated(String search, Pageable pageable) {
        return resources.findAllPsychologicalSupportPaginated(search, pageable);
    }

    @Override
    public Map<String, List<Resource>> getAllByPartnerId(UUID partnerId) {
        partners.findById(partnerId);
        return resources.getAllByPartnerId(partnerId);
    }
}
