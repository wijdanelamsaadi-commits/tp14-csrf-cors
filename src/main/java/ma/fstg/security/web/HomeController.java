package ma.fstg.security.web;

import ma.fstg.security.service.TransferService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
                                 @RequestParam double amount,
                                 Model model) {
        model.addAttribute("message", transferService.submitTransfer(beneficiary, amount));
        return "transfer-result";
    }
}
