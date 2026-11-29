package ma.fstg.security.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

@Service
public class TransferService {

    public String submitTransfer(String beneficiary, BigDecimal amount) {
        return "Transfer request saved for " + beneficiary + " with amount " + amount;
    }
}
