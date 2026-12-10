package com.scayle.adminapi.enums;

import com.google.gson.annotations.SerializedName;

public enum OrderDocumentType {
    @SerializedName("merchant_partial_invoice")
    VALUE_MERCHANT_PARTIAL_INVOICE("merchant_partial_invoice"),

    @SerializedName("return_cost_corrective_invoice")
    VALUE_RETURN_COST_CORRECTIVE_INVOICE("return_cost_corrective_invoice"),

    @SerializedName("email_shipment")
    VALUE_EMAIL_SHIPMENT("email_shipment"),

    @SerializedName("downpayment_invoice")
    VALUE_DOWNPAYMENT_INVOICE("downpayment_invoice"),

    @SerializedName("downpayment_corrective_invoice")
    VALUE_DOWNPAYMENT_CORRECTIVE_INVOICE("downpayment_corrective_invoice"),

    @SerializedName("invoice")
    VALUE_INVOICE("invoice"),

    @SerializedName("partial_invoice")
    VALUE_PARTIAL_INVOICE("partial_invoice"),

    @SerializedName("corrective_invoice")
    VALUE_CORRECTIVE_INVOICE("corrective_invoice"),

    @SerializedName("custom_corrective_invoice")
    VALUE_CUSTOM_CORRECTIVE_INVOICE("custom_corrective_invoice"),

    @SerializedName("historical_corrective_invoice")
    VALUE_HISTORICAL_CORRECTIVE_INVOICE("historical_corrective_invoice"),

    @SerializedName("merchant_invoice")
    VALUE_MERCHANT_INVOICE("merchant_invoice"),

    @SerializedName("merchant_corrective_invoice")
    VALUE_MERCHANT_CORRECTIVE_INVOICE("merchant_corrective_invoice");


    private final String val;

    OrderDocumentType(String val) {
        this.val = val;
    }

    @Override
    public String toString() {
        return val;
    }
}