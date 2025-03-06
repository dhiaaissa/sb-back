package com.inspark.sabeel.auth.domain.port.output;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.auth.domain.model.AuthUser;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IdentityProvider {

    Optional<AuthUser> findById(String id);

    Optional<AuthUser> findByEmail(String email);

    List<AuthUser> findByGroup(String groupId);

    Page<AuthUser> findAll(List<String> roles, String search, Pageable pageable);

    AuthUser create(
            AuthUser user,
            List<Role> roles,
            List<String> groups,
            List<String> requiredActions,
            boolean enabled,
            boolean emailVerified,
            boolean sendEmail);

    AuthUser update(AuthUser user);

    Optional<AuthUser> findByUsername(String username);

    /**
     * Example Usage: Optional<AuthUser> user =
     * identityProvider.findByCustomAttribute("username=inspark");
     */
    List<AuthUser> findByCustomAttribute(String query);

    List<AuthUser> findByRole(Role role);

    void deleteById(String id);

    AuthUser disableUser(String id);

    AuthUser enableUser(String id);

    AuthUser toggle(String userId);

    AuthUser updateLocale(String userId, Locale locale);
}
