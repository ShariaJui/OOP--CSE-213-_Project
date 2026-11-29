package com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class QualityFeedBack implements Serializable {
    private String farmerId;
    private String feedbackMsg;
    private LocalDateTime timestamp;

    public QualityFeedBack(String farmerId, String feedbackMsg, LocalDateTime timestamp) {
        this.farmerId = farmerId;
        this.feedbackMsg = feedbackMsg;
        this.timestamp = timestamp;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public String getFeedbackMsg() {
        return feedbackMsg;
    }

    public void setFeedbackMsg(String feedbackMsg) {
        this.feedbackMsg = feedbackMsg;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "QualityFeedBack{" +
                "farmerId='" + farmerId + '\'' +
                ", feedbackMsg='" + feedbackMsg + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
