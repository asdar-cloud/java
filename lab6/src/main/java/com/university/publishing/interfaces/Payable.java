package com.university.publishing.interfaces;

public interface Payable {
    void pay(double paymentAmount);
    boolean isPaid();
    double getContractAmount();
}
