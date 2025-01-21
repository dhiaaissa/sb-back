package com.inspark.sabeel.users.infrastructure.adapter.persistence;

import com.inspark.sabeel.auth.domain.enums.RoleType;
import com.inspark.sabeel.auth.infrastructure.entity.RoleEntity;
import com.inspark.sabeel.auth.infrastructure.repository.RoleRepository;
import com.inspark.sabeel.shared.annotation.PersistenceAdapter;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Admins;
import com.inspark.sabeel.users.infrastructure.adapter.specifications.UserSpecifications;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.mapper.UserMapper;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

@PersistenceAdapter
@RequiredArgsConstructor
@Transactional
public class AdminJpaAdapter implements Admins {

  private final UserRepository userRepository;
  private final UserMapper userMapper;
  private final RoleRepository roleRepository;

  @Override
  public Page<User> findAll(String criteria, Pageable pageable, RoleType role) {
    return userRepository
        .findAll(UserSpecifications.hasCriteria(criteria, role), pageable)
        .map(userMapper::toUser);
  }

  @Override
  public User save(User user) {
    RoleEntity roleEntity = roleRepository.findByName(RoleType.ADMIN);
    UserEntity userEntity = userMapper.toUserEntity(user);
    userEntity.setRoles(Set.of(roleEntity));
    UserEntity savedUser = userRepository.save(userEntity);
    return userMapper.toUser(savedUser);
  }

  @Override
  public Boolean deleteById(UUID id) {
    try {
      userRepository.deleteById(id);
      return true;
    } catch (Exception e) {
      return false;
    }
  }
}
