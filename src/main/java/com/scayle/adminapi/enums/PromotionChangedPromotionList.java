package com.scayle.adminapi.enums;

import com.google.gson.annotations.SerializedName;

public enum PromotionChangedPromotionList {
    @SerializedName("allow")
    VALUE_ALLOW("allow"),

    @SerializedName("block")
    VALUE_BLOCK("block");


    private final String val;

    PromotionChangedPromotionList(String val) {
        this.val = val;
    }

    @Override
    public String toString() {
        return val;
    }
}