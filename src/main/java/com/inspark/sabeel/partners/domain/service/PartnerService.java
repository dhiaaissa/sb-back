package com.inspark.sabeel.partners.domain.service;

import com.inspark.sabeel.auth.domain.model.AuthUser;
import com.inspark.sabeel.auth.domain.service.IdentityProviderService;
import com.inspark.sabeel.cloudstorage.domain.model.Blob;
import com.inspark.sabeel.cloudstorage.domain.service.CloudStorage;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.model.Partner;
import com.inspark.sabeel.partners.domain.model.PartnerProjection;
import com.inspark.sabeel.partners.domain.port.input.PartnerUseCases;
import com.inspark.sabeel.partners.domain.port.output.Partners;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

@DomainService
@RequiredArgsConstructor
public class PartnerService implements PartnerUseCases {

    private final Partners partners;
    private final CloudStorage cloudStorage;
    private final IdentityProviderService identityProviderService;

    @Override
    public Partner save(Partner partner, MultipartFile logo) {
        Blob savedProfilePicture = cloudStorage.uploadFile(logo);
        partner.setLogo(savedProfilePicture.url());
        if (Boolean.TRUE.equals(partner.getIsUser())) {
            AuthUser partnerUser = new AuthUser();
            partnerUser.setEmail(partner.getContactEmail());
            partnerUser.setUsername(partner.getContactEmail());
            partnerUser.setLastName(partner.getName());
            partnerUser.setFirstName(partner.getName());
            partnerUser.setPhoneNumber(partner.getContactPhone());
            partnerUser.setProfilePicture(savedProfilePicture.url());
            AuthUser savedUser = identityProviderService.createPartner(partnerUser);
            partner.setId(UUID.fromString(savedUser.getId()));
        } else {
            partner.setId(UUID.randomUUID());
        }

        return partners.save(partner);
    }

    @Override
    public Partner update(Partner partner, MultipartFile logo) {
        AuthUser partnerUser = new AuthUser();
        partnerUser.setId(partner.getId().toString());
        partnerUser.setEmail(partner.getContactEmail());
        partnerUser.setUsername(partner.getContactEmail());
        partnerUser.setLastName(partner.getName());
        partnerUser.setFirstName(partner.getName());
        partnerUser.setPhoneNumber(partner.getContactPhone());

        if (logo != null) {
            Partner OldPartner = findById(partner.getId());
            String oldLogo = OldPartner.getLogo();
            if (oldLogo != null) {
                String newLogo = cloudStorage.uploadFile(logo).url();
                partner.setLogo(newLogo);
                partnerUser.setProfilePicture(partner.getLogo());
                cloudStorage.deleteFile(oldLogo);
            }
            Blob savedProfilePicture = cloudStorage.uploadFile(logo);
            partner.setLogo(savedProfilePicture.url());
        }

        if (partner.getIsUser()) {
            identityProviderService.update(partnerUser);
        }

        return partners.update(partner, partner.getId());
    }

    @Override
    public void deleteById(UUID id) {
        findById(id);
        partners.deleteById(id);
    }

    @Override
    public Partner findById(UUID id) {
        return partners.findById(id)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.PARTNER_NOT_FOUND));
    }

    @Override
    public Page<Partner> findAllPaginated(String search, Pageable pageable) {
        return partners.findAllPaginated(search, pageable);
    }

    @Override
    public Page<Partner> findAllPaginatedByCity(String city, Pageable pageable) {
        return partners.findAllPaginatedbyCity(city, pageable);
    }

    @Override
    public List<Partner> findAll() {
        return partners.findAll();
    }

    @Override
    public List<PartnerProjection> findAllProjectedBy() {
        return partners.findAllProjectedBy();
    }

    @Override
    public Blob updateLogo(UUID partnerId, MultipartFile file) {
        Partner partner = findById(partnerId);
        Blob uploadFile = cloudStorage.uploadFile(file);
        String oldLogo = partner.getLogo();
        try {
            partner.setLogo(uploadFile.url());
            partners.update(partner, partnerId);
            if (oldLogo != null) {
                cloudStorage.deleteFile(oldLogo);
            }
            return uploadFile;
        } catch (Exception e) {
            cloudStorage.deleteFile(uploadFile.url());
            throw e;
        }
    }

    @Override
    public Boolean deleteLogo(UUID partnerId) {
        try {
            Partner partner = findById(partnerId);
            cloudStorage.deleteFile(partner.getLogo());
            partner.setLogo(null);
            partners.update(partner, partnerId);
            return true;
        } catch (Exception e) {
            throw new NotFoundException(NotFoundException.NotFoundExceptionType.PARTNER_NOT_FOUND);
        }
    }
}
