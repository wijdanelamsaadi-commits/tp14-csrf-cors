package ma.fstg.security;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser
class Tp14CsrfCorsApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void acceptsPositiveDecimalAmounts() throws Exception {
        mockMvc.perform(post("/transfer").with(csrf()).param("beneficiary", " Demo ").param("amount", "49.90"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("message", "Transfer request saved for Demo with amount 49.90"));
    }

    @Test
    void rejectsInvalidTransferDetails() throws Exception {
        for (String amount : new String[]{"-10", "0", "NaN"}) {
            mockMvc.perform(post("/transfer").with(csrf()).param("beneficiary", "Demo").param("amount", amount))
                    .andExpect(status().isBadRequest());
        }
        mockMvc.perform(post("/transfer").with(csrf()).param("beneficiary", " ").param("amount", "10"))
                .andExpect(status().isBadRequest());
    }
}
