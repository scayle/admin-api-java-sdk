package com.scayle.adminapi.enums;

import com.google.gson.annotations.SerializedName;

public enum PromotionChangedPromotionAction {
    @SerializedName("added")
    VALUE_ADDED("added"),

    @SerializedName("removed")
    VALUE_REMOVED("removed");


    private final String val;

    PromotionChangedPromotionAction(String val) {
        this.val = val;
    }

    @Override
    public String toString() {
        return val;
    }
}