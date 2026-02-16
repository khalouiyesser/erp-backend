package tn.khalouisoft.erp_backend.services

import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import tn.khalouisoft.erp_backend.dtos.auth.AuthResponse
import tn.khalouisoft.erp_backend.dtos.auth.LoginRequest
import tn.khalouisoft.erp_backend.dtos.auth.RegisterRequest
import tn.khalouisoft.erp_backend.dtos.auth.UserDto
import tn.khalouisoft.erp_backend.entities.models.User
import tn.khalouisoft.erp_backend.repository.UserRepository
import tn.khalouisoft.erp_backend.security.JwtService


@Service
class AuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
    private val authManager: AuthenticationManager
) {
    fun login(request: LoginRequest): AuthResponse {
        authManager.authenticate(
            UsernamePasswordAuthenticationToken(request.email, request.password)
        )
        val user = userRepository.findByEmail(request.email)
            .orElseThrow { RuntimeException("Utilisateur introuvable") }
        val token = jwtService.generateToken(user.email)
        return AuthResponse(
            token = token,
            user = UserDto(user.id, user.nom, user.email, user.role.name)
        )
    }

    fun register(request: RegisterRequest): AuthResponse {
        if (userRepository.existsByEmail(request.email))
            throw RuntimeException("Email déjà utilisé: ${request.email}")
        val user = User(
            nom = request.nom,
            email = request.email,
            password = passwordEncoder.encode(request.password),
            role = request.role
        )
        val saved = userRepository.save(user)
        val token = jwtService.generateToken(saved.email)
        return AuthResponse(
            token = token,
            user = UserDto(saved.id, saved.nom, saved.email, saved.role.name)
        )
    }
}