package org.ocp;

import org.springframework.stereotype.Component;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

@Component
public class LoginRateLimiter {

    private static final long WINDOW = 15 * 60 * 1000L;
    private static final int EMAIL_LIMIT = 5;
    private static final int IP_LIMIT = 30;
    private static final int MAX_ENTRIES = 20000;

    private record Attempt(int count, long expiresAt) {}

    private final Map<String, Attempt> attempts = new HashMap<>();

    public synchronized void check(String email, String ip) {

        long now = System.currentTimeMillis();

        attempts.entrySet().removeIf(
            entry -> entry.getValue().expiresAt() <= now
        );

        String emailKey = "email:" +
            email.trim().toLowerCase(Locale.ROOT);

        String ipKey = "ip:" + ip;

        if (attempts.size() >= MAX_ENTRIES - 2) {
            reject();
        }

        verify(emailKey, EMAIL_LIMIT);
        verify(ipKey, IP_LIMIT);

        increment(emailKey, now);
        increment(ipKey, now);
    }

    private void verify(String key, int limit) {
        Attempt attempt = attempts.get(key);

        if (attempt != null && attempt.count() >= limit) {
            reject();
        }
    }

    private void increment(String key, long now) {
        Attempt previous = attempts.get(key);

        attempts.put(
            key,
            previous == null
                ? new Attempt(1, now + WINDOW)
                : new Attempt(
                    previous.count() + 1,
                    previous.expiresAt()
                )
        );
    }

    public synchronized void success(String email) {
        attempts.remove(
            "email:" + email.trim().toLowerCase(Locale.ROOT)
        );
    }

    private void reject() {
        throw new ResponseStatusException(
            HttpStatus.TOO_MANY_REQUESTS
        );
    }
}
