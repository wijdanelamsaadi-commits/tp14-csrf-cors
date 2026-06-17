package ma.fstg.security.service;

import org.springframework.stereotype.Service;

@Service
public class TransferService {

    public String submitTransfer(String beneficiary, double amount) {
        return "Transfer request saved for " + beneficiary + " with amount " + amount;
    }
}
