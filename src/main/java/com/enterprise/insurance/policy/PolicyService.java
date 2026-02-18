
package com.enterprise.insurance.policy;
import com.enterprise.insurance.payment.PaymentService;
import com.enterprise.insurance.repository.PolicyRepository;
import com.enterprise.insurance.underwriting.UnderwritingService;

public class PolicyService {

    private PaymentService paymentService = new PaymentService();
    private PolicyRepository repository = new PolicyRepository();
    private UnderwritingService underwritingService = new UnderwritingService();

    public String issuePolicy(String policyNo, double premium) {

        if(!underwritingService.evaluateRisk(policyNo)) {
            return "RISK_REJECTED";
        }

        boolean paid = paymentService.processPayment(policyNo, premium);
        if(!paid) {
            return "PAYMENT_FAILED";
        }

        repository.save(policyNo, premium);
        return "POLICY_ACTIVE_" + policyNo;
    }
}
