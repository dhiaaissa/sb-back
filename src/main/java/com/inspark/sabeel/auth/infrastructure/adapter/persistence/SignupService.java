package com.inspark.sabeel.auth.infrastructure.adapter.persistence;

import com.inspark.sabeel.auth.domain.enums.RoleType;
import com.inspark.sabeel.auth.infrastructure.entity.RoleEntity;
import com.inspark.sabeel.auth.infrastructure.repository.RoleRepository;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.mapper.UserMapper;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@RequiredArgsConstructor
public class SignupService {

  private final RoleRepository rolesRepository;
  private final PasswordEncoder passwordEncoder;
  private final UserRepository userRepository;
  private final UserMapper userMapper;

  @Transactional
  public User signUp(User authUser) {
    log.info("Signing up user: {}", authUser.getEmail());

    // Encode password and set roles
    if (authUser.getPassword() != null) {
      authUser.setPassword(passwordEncoder.encode(authUser.getPassword()));
    }

    RoleEntity roleEntity = rolesRepository.findByName(RoleType.USER);
    // Map User to UserEntity
    UserEntity userEntity = userMapper.toUserEntity(authUser);
    userEntity.setFailedLoginAttempts((short) 0);
    userEntity.setEnabled(true);
    userEntity.setNotificationPreference(NotificationPreference.ALL);
    userEntity.setRoles(Set.of(roleEntity));
    // Save the UserEntity first to avoid transient exception
    var savedUserEntity = userRepository.save(userEntity);
    User savedUser = userMapper.toUser(savedUserEntity);
    log.info("User signed up successfully: {}", savedUser.getEmail());
    return savedUser;
  }
}
