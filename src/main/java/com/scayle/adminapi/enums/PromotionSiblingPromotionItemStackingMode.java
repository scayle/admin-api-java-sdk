package com.scayle.adminapi.enums;

import com.google.gson.annotations.SerializedName;

public enum PromotionSiblingPromotionItemStackingMode {
    @SerializedName("multiple")
    VALUE_MULTIPLE("multiple"),

    @SerializedName("single")
    VALUE_SINGLE("single");


    private final String val;

    PromotionSiblingPromotionItemStackingMode(String val) {
        this.val = val;
    }

    @Override
    public String toString() {
        return val;
    }
}