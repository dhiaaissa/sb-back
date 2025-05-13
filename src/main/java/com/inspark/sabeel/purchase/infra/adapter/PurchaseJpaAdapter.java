package com.inspark.sabeel.purchase.infra.adapter;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.partners.infrastructure.entity.FinancialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.PsychologicalSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.SocialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.mapper.ResourceMapper;
import com.inspark.sabeel.partners.infrastructure.repository.resources.FinancialSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.PsychologicalSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.SocialSupportRepository;
import com.inspark.sabeel.purchase.domain.port.output.PurchaseRepositoryPort;
import com.inspark.sabeel.shared.annotation.PersistenceAdapter;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.mapper.UserMapper;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
@Transactional
public class PurchaseJpaAdapter implements PurchaseRepositoryPort {

	private final UserRepository userRepository;
	private final FinancialSupportRepository financialSupportRepository;
	private final SocialSupportRepository socialSupportRepository;
	private final PsychologicalSupportRepository psychologicalSupportRepository;
	private final UserMapper userMapper;
	private final ResourceMapper resourceMapper;

	@Override
	public void addFinancialSupport(UUID userId, UUID financialSupportId) {
		UserEntity user = userRepository
			.findById(userId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
		FinancialSupportEntity financialSupport = financialSupportRepository
			.findById(financialSupportId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.FINANCIAL_SUPPORT_NOT_FOUND));
		user.getFinancialSupports().add(financialSupport);
		UserEntity savedUser = userRepository.save(user);
		userMapper.toUser(savedUser);
	}

	@Override
	public void addSocialSupport(UUID userId, UUID socialSupportId) {
		UserEntity user = userRepository
			.findById(userId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
		SocialSupportEntity socialSupport = socialSupportRepository
			.findById(socialSupportId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.SOCIAL_SUPPORT_NOT_FOUND));
		user.getSocialSupports().add(socialSupport);
		UserEntity savedUser = userRepository.save(user);
		userMapper.toUser(savedUser);
	}



	@Override
	public void addPsychologicalSupport(UUID userId, UUID psychologicalSupportId) {
		UserEntity user = userRepository
			.findById(userId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
		PsychologicalSupportEntity psychologicalSupport = psychologicalSupportRepository
			.findById(psychologicalSupportId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.PSYCHOLOGICAL_SUPPORT_NOT_FOUND));
		user.getPsychologicalSupports().add(psychologicalSupport);
		UserEntity savedUser = userRepository.save(user);
		userMapper.toUser(savedUser);
	}

	@Override
	public List<FinancialSupport> getFinancialSupportsByUser(UUID userId) {
		UserEntity user = userRepository
			.findById(userId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
		return resourceMapper.toFinancialSupports(user.getFinancialSupports());
	}
	@Override
	public List<SocialSupport> getSocialSupportsByUser(UUID userId) {
		UserEntity user = userRepository
			.findById(userId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
		return resourceMapper.toSocialSupports(user.getSocialSupports());
	}
	@Override
	public List<PsychologicalSupport> getPsychologicalSupportsByUser(UUID userId) {
		UserEntity user = userRepository
			.findById(userId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
		return resourceMapper.toPsychologicalSupports(user.getPsychologicalSupports());
	}

	@Override
	public Boolean isExistingFinancialSupportInUser(UUID userId, UUID financialSupportId) {
		UserEntity user = userRepository
			.findById(userId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
		return user.getFinancialSupports().stream()
			.anyMatch(financialSupport -> financialSupport.getId().equals(financialSupportId));
	}
	@Override
	public Boolean isExistingSocialSupportInUser(UUID userId, UUID socialSupportId) {
		UserEntity user = userRepository
			.findById(userId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
		return user.getSocialSupports().stream()
			.anyMatch(socialSupport -> socialSupport.getId().equals(socialSupportId));
	}
	@Override
	public Boolean isExistingPsychologicalSupportInUser(UUID userId, UUID psychologicalSupportId) {
		UserEntity user = userRepository
			.findById(userId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
		return user.getPsychologicalSupports().stream()
			.anyMatch(psychologicalSupport -> psychologicalSupport.getId().equals(psychologicalSupportId));
	}

	@Override
	public User getAllSupportsByUser(UUID userId) {
		UserEntity user = userRepository
			.findById(userId)
			.orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
		return userMapper.toUser(user);
	}
}
