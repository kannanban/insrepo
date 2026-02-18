
package com.enterprise.insurance.claims;
import com.enterprise.insurance.repository.ClaimsRepository;

public class ClaimsService {

    private ClaimsRepository repository = new ClaimsRepository();

    public String registerClaim(String policyNo) {
        repository.save(policyNo);
        return "CLAIM_REGISTERED_" + policyNo;
    }
}
