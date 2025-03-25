package com.inspark.sabeel.partners.domain.port.output;

import com.inspark.sabeel.partners.domain.model.Partner;
import com.inspark.sabeel.partners.domain.model.PartnerProjection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Partners {
    Partner save(Partner partner);

    Partner update(Partner partner, UUID id);

    void deleteById(UUID id);

    Optional<Partner> findById(UUID id);

    List<Partner> findAll();

    List<PartnerProjection> findAllProjectedBy();

    Page<Partner> findAllPaginated(String search, Pageable pageable);

    Page<Partner> findAllPaginatedbyCity(String city, Pageable pageable);
}
