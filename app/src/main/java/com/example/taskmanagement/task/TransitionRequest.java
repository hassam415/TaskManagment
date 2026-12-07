package com.example.taskmanagement.task;

import com.google.gson.annotations.SerializedName;

public class TransitionRequest {

    private String status;

    @SerializedName("hold_reason")
    private String holdReason;

    @SerializedName("completion_notes")
    private String completionNotes;

    @SerializedName("review_feedback")
    private String reviewFeedback;

    @SerializedName("cancellation_reason")
    private String cancellationReason;

    public TransitionRequest(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setHoldReason(String holdReason) {
        this.holdReason = holdReason;
    }

    public void setCompletionNotes(String completionNotes) {
        this.completionNotes = completionNotes;
    }

    public void setReviewFeedback(String reviewFeedback) {
        this.reviewFeedback = reviewFeedback;
    }

    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }
}

