package com.example.taskmanagement.task;

public class StatusTransition {
    String value,label,color,reason_field,reason_label;
    boolean requires_reason;
    int min_characters;

    public StatusTransition() {
    }

    public void setMin_characters(int min_characters) {
        this.min_characters = min_characters;
    }

    public StatusTransition(String value, String label, String color, String reason_field, String reason_label, boolean requires_reason, int min_characters) {
        this.value = value;
        this.label = label;
        this.color = color;
        this.reason_field = reason_field;
        this.reason_label = reason_label;
        this.requires_reason = requires_reason;
        this.min_characters = min_characters;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getReason_field() {
        return reason_field;
    }

    public void setReason_field(String reason_field) {
        this.reason_field = reason_field;
    }

    public String getReason_label() {
        return reason_label;
    }

    public void setReason_label(String reason_label) {
        this.reason_label = reason_label;
    }

    public boolean isRequires_reason() {
        return requires_reason;
    }

    public void setRequires_reason(boolean requires_reason) {
        this.requires_reason = requires_reason;
    }

    public double getMin_characters() {
        return min_characters;
    }


}
