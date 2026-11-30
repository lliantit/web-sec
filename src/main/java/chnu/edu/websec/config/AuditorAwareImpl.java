package chnu.edu.websec.config;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

/*
  @author   qwert
  @project   web-sec
  @class  AuditorAwareImpl
  @version  1.1.0
  @since 13.10.2026 - 16.51

  Автор змін береться з поточного користувача (ім'я з JWT / Basic).
  Якщо користувача немає (наприклад, початкове заповнення бази) - "system".
*/
public class AuditorAwareImpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            return Optional.of("system");
        }
        return Optional.of(auth.getName());
    }
}