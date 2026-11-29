package com.example.simulating_operations_of_a_dairy_firm.Siam_Mahboob.Sale_Distribution_Officer;

import java.io.Serial;
import java.io.Serializable;

public class LogDealerProductReturn  implements Serializable {


    final private String returnId;
    final private String dealerId;
    final private String chalanRef;
    final private int returnedItemCount;
    final private String returnReason;
    private String creditNoteStatus;

    public LogDealerProductReturn(String returnId, String dealerId, String chalanRef, int returnedItemCount, String returnReason, String creditNoteStatus) {
        this.returnId = returnId;
        this.dealerId = dealerId;
        this.chalanRef = chalanRef;
        this.returnedItemCount = returnedItemCount;
        this.returnReason = returnReason;
        this.creditNoteStatus = creditNoteStatus;
    }

    public String getReturnId() {
        return returnId;
    }

    public String getDealerId() {
        return dealerId;
    }

    public String getChalanRef() {
        return chalanRef;
    }

    public int getReturnedItemCount() {
        return returnedItemCount;
    }

    public String getReturnReason() {
        return returnReason;
    }

    public String getCreditNoteStatus() {
        return creditNoteStatus;
    }

    public void setCreditNoteStatus(String creditNoteStatus) {
        this.creditNoteStatus = creditNoteStatus;
    }

    @Override
    public String toString() {
        return "LogDealerProductReturn{" +
                "returnId='" + returnId + '\'' +
                ", dealerId='" + dealerId + '\'' +
                ", chalanRef='" + chalanRef + '\'' +
                ", returnedItemCount=" + returnedItemCount +
                ", returnReason='" + returnReason + '\'' +
                ", creditNoteStatus='" + creditNoteStatus + '\'' +
                '}';
    }
}
