package com.inspark.sabeel.partners.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.partners.domain.model.Partner;
import com.inspark.sabeel.partners.domain.model.Training;
import com.inspark.sabeel.partners.domain.port.input.TrainingUseCases;
import com.inspark.sabeel.partners.domain.port.output.Partners;
import com.inspark.sabeel.partners.domain.port.output.Trainings;
import com.inspark.sabeel.shared.annotation.DomainService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@DomainService
@RequiredArgsConstructor
public class TrainingService implements TrainingUseCases {

    private final Trainings trainings;
    private final Partners partners;

    @Override
    public Training create(Training training, UUID partnerId) {
        Partner partner = this.partners
                .findById(partnerId)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.PARTNER_NOT_FOUND));
        training.setPartner(partner);
        training.setType(OpportunityType.TRAINING);
        return this.trainings.create(training);
    }

    @Override
    public Training update(Training training) {
        return this.trainings.update(training);
    }

    @Override
    public Training findById(UUID id) {
        return this.trainings
                .findById(id)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.TRAINING_NOT_FOUND));
    }

    @Override
    public List<Training> findAll() {
        return this.trainings.findAll();
    }

    @Override
    public Page<Training> findAllPaginated(String search, Pageable pageable, UUID partnerId) {
        return this.trainings.findAllPaginated(search, pageable, partnerId);
    }

    @Override
    public void deleteById(UUID id) {
        this.trainings.deleteById(id);
    }

	@Override
	public List<Training> findFavoriteTrainings() {
		return this.trainings.findFavoriteTrainings();
	}
}
