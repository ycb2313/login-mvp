package com.demo;

import java.util.function.Supplier;

public class LoginServiceTest {
    private static int passed = 0;
    private static int total = 0;
    private static void check(String name, boolean ok) {
        total++;
        if (!ok) throw new AssertionError(name);
        passed++;
        System.out.println("PASS  " + name);
    }
    public static void main(String[] args) {
        LoginService s = new LoginService();
        check("TC-01 valid credentials", () -> s.login("admin", "password123") != null);
        check("TC-02 wrong password", () -> s.login("admin", "wrong") == null);
        check("TC-03 empty account", () -> s.login("", "password123") == null);
        check("TC-04 unknown user", () -> s.login("unknown", "password123") == null);
        check("TC-05 fifth failure locks", () -> { for(int i=0;i<5;i++) s.login("admin", "wrong"); return s.isLocked("admin"); });
        check("TC-06 locked account rejected", () -> s.login("admin", "password123") == null);
        LoginService s2 = new LoginService();
        check("TC-07 captcha required", () -> s2.loginWithCaptcha("admin", "password123", "0000", "1234") == null);
        check("TC-08 captcha accepted", () -> s2.loginWithCaptcha("admin", "password123", "1234", "1234") != null);
        System.out.printf("RESULT %d/%d passed%n", passed, total);
    }
    private static void check(String name, Supplier<Boolean> test) { check(name, test.get()); }
}
