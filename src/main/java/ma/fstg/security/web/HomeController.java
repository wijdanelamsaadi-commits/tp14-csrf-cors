package ma.fstg.security.web;

import java.math.BigDecimal;
import ma.fstg.security.service.TransferService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class HomeController {

    private final TransferService transferService;

    public HomeController(TransferService transferService) {
        this.transferService = transferService;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/transfer")
    public String transferForm(Authentication authentication, Model model) {
        model.addAttribute("username", authentication.getName());
        return "transfer";
    }

    @PostMapping("/transfer")
    public String submitTransfer(@RequestParam String beneficiary,
                                 @RequestParam BigDecimal amount,
                                 Model model) {
        if (beneficiary.isBlank() || amount.signum() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Enter a beneficiary and a positive amount.");
        }
        model.addAttribute("message", transferService.submitTransfer(beneficiary.strip(), amount));
        return "transfer-result";
    }
}
