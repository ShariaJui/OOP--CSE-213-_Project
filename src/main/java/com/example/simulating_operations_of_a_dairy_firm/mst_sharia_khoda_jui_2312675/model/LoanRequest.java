package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;

public class LoanRequest implements Serializable {
    private String requestLoanId;
    private String farmerId;
    private double loanAmount;
    private String terms;
    private String loanStatus;

    public LoanRequest(String requestLoanId, String farmId, double loanAmount, String terms, String loanStatus) {
        this.requestLoanId = requestLoanId;
        this.farmerId = farmId;
        this.loanAmount = loanAmount;
        this.terms = terms;
        this.loanStatus = loanStatus;
    }

    public String getRequestLoanId() {
        return requestLoanId;
    }

    public void setRequestLoanId(String requestLoanId) {
        this.requestLoanId = requestLoanId;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmId) {
        this.farmerId = farmId;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getTerms() {
        return terms;
    }

    public void setTerms(String terms) {
        this.terms = terms;
    }

    public String getLoanStatus() {
        return loanStatus;
    }

    public void setLoanStatus(String loanStatus) {
        this.loanStatus = loanStatus;
    }

    @Override
    public String toString() {
        return "LoanRequest{" +
                "requestLoanId='" + requestLoanId + '\'' +
                ", farmId='" + farmerId + '\'' +
                ", loanAmount=" + loanAmount +
                ", terms='" + terms + '\'' +
                ", loanStatus='" + loanStatus + '\'' +
                '}';
    }
}
