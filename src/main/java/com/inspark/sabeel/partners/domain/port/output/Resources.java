package com.inspark.sabeel.partners.domain.port.output;

import com.inspark.sabeel.partners.domain.model.Resource;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Resources {
  Resource create(Resource resource);

  Resource update(Resource resource);

  void deleteById(UUID resourceId);

  Optional<Resource> getById(UUID id);

  List<Resource> getAllResources();

  Page<Resource> findAllPaginated(String search, Pageable pageable);

  List<Resource> getAllByPartnerId(UUID partnerId);
}
