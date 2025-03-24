package com.inspark.sabeel.partners.domain.port.output;

import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.Resource;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Resources {
    Resource create(Resource resource);

    Resource update(Resource resource);

    void deleteById(UUID resourceId, String type);

    void deleteAll();

    Optional<Resource> getById(UUID id, String type);

    List<Resource> getAllByType(String type);

    Map<String, List<Resource>> getAllByTypeGrouped();

    Page<SocialSupport> findAllSocialSupportPaginated(String search, Pageable pageable, SocialSupportType type);

    Page<FinancialSupport> findAllFinancialSupportPaginated(String search, Pageable pageable);

    Page<PsychologicalSupport> findAllPsychologicalSupportPaginated(String search, Pageable pageable);

    Map<String, List<Resource>> getAllByPartnerId(UUID partnerId);
}
