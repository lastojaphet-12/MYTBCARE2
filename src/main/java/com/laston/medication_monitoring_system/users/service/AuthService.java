package com.laston.medication_monitoring_system.users.service;

import com.laston.medication_monitoring_system.users.dto.AuthRequest;
import com.laston.medication_monitoring_system.users.dto.AuthResponse;

public interface AuthService {
    AuthResponse register(AuthRequest request);
    AuthResponse login(AuthRequest request);
    java.util.UUID forgotPassword(com.laston.medication_monitoring_system.users.dto.ForgotRequest request);
    void resetPassword(com.laston.medication_monitoring_system.users.dto.ResetRequest request);
}
