package com.demo;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

/** Login domain service used by the process experiment. */
public class LoginService {
    private static final String VALID_USER = "admin";
    private static final String VALID_PASSWORD_HASH = sha256("password123");
    private static final int MAX_FAILURES = 5;
    private static final long LOCK_MILLIS = 15 * 60 * 1000L;
    private final Map<String, Integer> failures = new HashMap<>();
    private final Map<String, Long> lockedUntil = new HashMap<>();

    public String login(String username, String password) {
        if (isBlank(username) || isBlank(password)) return null;
        long now = System.currentTimeMillis();
        if (lockedUntil.getOrDefault(username, 0L) > now) return null;
        if (VALID_USER.equals(username) && VALID_PASSWORD_HASH.equals(sha256(password))) {
            failures.remove(username);
            return "TOKEN-" + now;
        }
        int count = failures.getOrDefault(username, 0) + 1;
        failures.put(username, count);
        if (count >= MAX_FAILURES) {
            lockedUntil.put(username, now + LOCK_MILLIS);
        }
        return null;
    }

    public String loginWithCaptcha(String username, String password, String captchaInput, String captchaCode) {
        if (isBlank(captchaInput) || !captchaInput.equalsIgnoreCase(captchaCode)) return null;
        return login(username, password);
    }

    public boolean isLocked(String username) {
        return lockedUntil.getOrDefault(username, 0L) > System.currentTimeMillis();
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private static String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder result = new StringBuilder();
            for (byte b : bytes) result.append(String.format("%02x", b));
            return result.toString();
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-256 unavailable", ex);
        }
    }
}
