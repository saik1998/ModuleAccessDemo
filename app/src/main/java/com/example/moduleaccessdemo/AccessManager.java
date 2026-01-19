package com.example.moduleaccessdemo;

import java.util.Date;
import java.util.List;

public class AccessManager {

    public boolean isInCoolingPeriod(User user) {
        Date now = new Date();
        Date start = DateTimeUtils.parseIsoUtc(user.getCoolingStartTime());
        Date end = DateTimeUtils.parseIsoUtc(user.getCoolingEndTime());

        if (start == null || end == null) return false;

        return now.after(start) && now.before(end);
    }

    public long getRemainingCoolingMillis(User user) {
        Date now = new Date();
        Date end = DateTimeUtils.parseIsoUtc(user.getCoolingEndTime());

        if (end == null) return 0;

        long remaining = end.getTime() - now.getTime();
        return Math.max(0, remaining);
    }

    public String getCoolingCountdownText(User user) {
        long remaining = getRemainingCoolingMillis(user);
        if (remaining <= 0) return "";
        return "Cooling ends in " + DateTimeUtils.formatCountdown(remaining);
    }

    public AccessResult canAccessModule(User user, Module module) {

        // 1) Cooling period lockout
        if (isInCoolingPeriod(user)) {
            return AccessResult.denied("Access denied: cooling period");
        }

        // 2) Role-based access control
        if (!"active".equalsIgnoreCase(user.getUserType())) {
            return AccessResult.denied("Access denied: inactive user");
        }

        // 3) Module permission check
        List<String> allowedModules = user.getAccessibleModules();
        if (allowedModules == null || !allowedModules.contains(module.getId())) {
            return AccessResult.denied("Access denied: no permission");
        }

        return AccessResult.allowed();
    }

    // Result Wrapper
    public static class AccessResult {
        public final boolean allowed;
        public final String message;

        private AccessResult(boolean allowed, String message) {
            this.allowed = allowed;
            this.message = message;
        }

        public static AccessResult allowed() {
            return new AccessResult(true, "Allowed");
        }

        public static AccessResult denied(String msg) {
            return new AccessResult(false, msg);
        }
    }
}

