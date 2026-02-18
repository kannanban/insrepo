
package com.enterprise.insurance.integration;

public class GatewayClient {

    public boolean charge(String policyNo, double amount) {
        if(amount <= 0) return false;
        return true;
    }
}
