package ma.fstg.security.web;

import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @GetMapping("/api/profile")
    public Map<String, Object> profile(Authentication authentication) {
        return Map.of(
                "username", authentication.getName(),
                "authorities", authentication.getAuthorities()
        );
    }

    @GetMapping("/admin/status")
    public Map<String, String> adminStatus(Authentication authentication) {
        return Map.of(
                "message", "Admin access granted",
                "username", authentication.getName()
        );
    }
}
