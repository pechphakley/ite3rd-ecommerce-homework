package co.istad.phakley.ite3rdecommerce.features.auth;


import co.istad.phakley.ite3rdecommerce.features.auth.dto.RegisterRequest;
import co.istad.phakley.ite3rdecommerce.features.auth.dto.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest registerRequest);
}