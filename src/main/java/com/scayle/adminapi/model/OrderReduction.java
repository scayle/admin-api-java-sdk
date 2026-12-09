package com.scayle.adminapi.model;

import java.util.List;
import java.util.Map;

import com.google.gson.annotations.SerializedName;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class OrderReduction extends AbstractModel  {
    /**
    * Reduction identifier
    */
    @SerializedName("id")
    String id;

    /**
    * 
    */
    @SerializedName("amount")
    OrderReductionAmount amount;

    /**
    * The category of the applied reduction. Possible values: sale, campaign, voucher, promotion, promotionCode.
    */
    @SerializedName("category")
    String category;

    /**
    * Possible values: relative, absolute
    */
    @SerializedName("type")
    String type;

    /**
    * Promotion or voucher code (for promotion / voucher reductions)
    */
    @SerializedName("code")
    String code;

    /**
    * Display name (for promotion reduction)
    */
    @SerializedName("displayName")
    String displayName;

    /**
    * Whether this reduction is eligible to be advertised under the strict LPL30D rule.
When false, sale/campaign presentation should be suppressed for this reduction;
the underlying price data is unchanged.

**Only returned for item-level reductions** (`items[].price.appliedReductions`, see `OrderItemPrice`),
and may be omitted there when not available.
**Never returned for order-level reductions** (`cost.appliedReductions`, see `OrderCost`).

    */
    @SerializedName("isEffective")
    Boolean isEffective;

}