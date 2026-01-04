package com.eazybytes.accounts.audit;

import com.eazybytes.accounts.AppConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component("auditAwareImpl")
@RequiredArgsConstructor
public class AuditorAwareImpl implements AuditorAware<String> {

    private final AppConfig appConfig;

    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of(appConfig.getUsername());
    }
}
