package com.university.publishing.interfaces;

public interface Contractable {
    void signContract(String contractNumber, double amount);
    boolean isContractSigned();
    String getContractNumber();
}
