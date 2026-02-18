
package com.enterprise.insurance.controller;
import com.enterprise.insurance.policy.PolicyService;

public class PolicyController {
    private PolicyService service = new PolicyService();

    public String issuePolicy(String policyNo, double premium) {
        return service.issuePolicy(policyNo, premium);
    }
}
