package devPilot.backend.services;

import java.util.Map;
import java.util.UUID;

import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.stereotype.Service;

import devPilot.backend.entity.User;
import devPilot.backend.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class UserService {
    public final UserRepository userRepository;
    public final TextEncryptor textEncryptor;
    
    @org.springframework.transaction.annotation.Transactional (readOnly = true)
    public User requiredById(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));
    }

    public String decryptAccessToken(User user) {
        return textEncryptor.decrypt(user.getAccessToken());
    }
    
    private static long toLong(Object value) {
        if (value instanceof Number number) {
            return number.longValue();
        }
        return Long.parseLong(value.toString());
    }

    public User upsertFromGitHub(Map<String,Object> attributes, String accessToken, String scopes) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'upsertFromGitHub'");
    }
}
