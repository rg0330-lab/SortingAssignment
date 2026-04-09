
package com.bank.sorting;

public class Asset {
    String name;
    double returnRate; // %
    double volatility; // standard deviation

    public Asset(String name, double returnRate, double volatility) {
        this.name = name;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    public String toString() {
        return name + ":" + returnRate + "%";
    }
}
