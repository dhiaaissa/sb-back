package com.inspark.sabeel.partners.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.model.Resource;
import com.inspark.sabeel.partners.domain.port.input.ResourceUseCases;
import com.inspark.sabeel.partners.domain.port.output.Resources;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@DomainService
@RequiredArgsConstructor
public class ResourceService implements ResourceUseCases {

  private final Resources resources;

  @Override
  public Resource create(Resource resource) {
    return resources.create(resource);
  }

  @Override
  public Resource update(Resource resource) {
    return resources.update(resource);
  }

  @Override
  public void deleteById(UUID resourceId) {
    getById(resourceId);
    resources.deleteById(resourceId);
  }

  @Override
  public Resource getById(UUID id) {
    return resources
        .getById(id)
        .orElseThrow(
            () ->
                new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND));
  }

  @Override
  public List<Resource> getAllResources() {
    return resources.getAllResources();
  }

  @Override
  public Page<Resource> findAllPaginated(String search, Pageable pageable) {
    return resources.findAllPaginated(search, pageable);
  }

  @Override
  public List<Resource> getAllByPartnerId(UUID partnerId) {
    return resources.getAllByPartnerId(partnerId);
  }
}
