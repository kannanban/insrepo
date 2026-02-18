
package com.enterprise.insurance.payment;
import com.enterprise.insurance.integration.GatewayClient;

public class PaymentService {

    private GatewayClient gateway = new GatewayClient();

    public boolean processPayment(String policyNo, double amount) {
        return gateway.charge(policyNo, amount);
    }
}
