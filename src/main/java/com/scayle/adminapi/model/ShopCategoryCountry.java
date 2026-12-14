package com.scayle.adminapi.model;

import java.util.List;
import java.util.Map;

import com.google.gson.annotations.SerializedName;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ShopCategoryCountry extends AbstractModel  {
    /**
    * ISO 3166 alpha 2 country code.
    */
    @SerializedName("countryCode")
    String countryCode;

    /**
    * Id of Shop Country.
    */
    @SerializedName("shopCountryId")
    Integer shopCountryId;

    /**
    * String representation of the URL path to the category.
    */
    @SerializedName("path")
    String path;

    /**
    * Declares whether the shop category is active or not.
    */
    @SerializedName("isActive")
    Boolean isActive;

    /**
    * Declares whether the shop category is visible in the shop or not.
    */
    @SerializedName("isVisible")
    Boolean isVisible;

    /**
    * Declares whether the shop category country should be excluded from search.
    */
    @SerializedName("isExcludedFromSearch")
    Boolean isExcludedFromSearch;

    public void setIsExcludedFromSearch(Boolean value) {
        if (value == null) {
            this.setNull("isExcludedFromSearch");
        }
        this.isExcludedFromSearch = value;
    }
    /**
    * Declares whether the shop category country should still be included in search results while it is invisible.
    */
    @SerializedName("isIncludedInSearchWhenInvisible")
    Boolean isIncludedInSearchWhenInvisible;

    /**
    * The properties assigned to the shop category.
    */
    @SerializedName("properties")
    List<ShopCategoryProperty> properties;

    /**
    * 
    */
    @SerializedName("customData")
    Object customData;

    public void setCustomData(Object value) {
        if (value == null) {
            this.setNull("customData");
        }
        this.customData = value;
    }
    /**
    * System smart sorting key or custom smart sorting key from the catalog.
    */
    @SerializedName("smartSortingKey")
    Object smartSortingKey;

    public void setSmartSortingKey(Object value) {
        if (value == null) {
            this.setNull("smartSortingKey");
        }
        this.smartSortingKey = value;
    }
    /**
    * A custom sorting key that will be applied to sort the products displayed in a shopCategoryCountry.
    */
    @SerializedName("customSortingKey")
    String customSortingKey;

    public void setCustomSortingKey(String value) {
        if (value == null) {
            this.setNull("customSortingKey");
        }
        this.customSortingKey = value;
    }
    /**
    * Customer segment sorting overrides for this shop category country.
Each item must include at least one of `smartSortingKey` or `customSortingKey`, and a priority. An item with neither key is rejected.
Returned on shop category reads when `with=countries.customerSegmentOverrides` is set, and on shop category country reads when `with=customerSegmentOverrides` is set.
On write, omit the property to leave existing assignments unchanged, send an empty array to remove them, or send items to replace the full set.
Each `customerSegmentId` and each `priority` must be unique. At most 30 overrides are accepted.
Only active customer segments can be attached.
Overrides are accepted only when `smartSortingKey` or `customSortingKey` is also present in the same request.

    */
    @SerializedName("customerSegmentOverrides")
    List<ShopCategoryCountryCustomerSegmentOverride> customerSegmentOverrides;

    /**
    * 
    */
    @SerializedName("seo")
    Object seo;

    /**
    * SEO filter conditions of the shop category in this shop country: filter combinations, each with its own SEO texts.
Returned on shop category reads when `with=countries.seoFilterConditions` is set, and on shop category country reads when `with=seoFilterConditions` is set.
On write, omit the property or send `null` to leave the stored conditions unchanged, send an empty array to remove them, or send items to replace the full list.
A write of `seo` never changes the conditions, and a write of the conditions never changes `seo`.
At most 100 conditions are accepted per shop category and shop country.

    */
    @SerializedName("seoFilterConditions")
    List<ShopCategoryCountrySeoFilterCondition> seoFilterConditions;

    public void setSeoFilterConditions(List<ShopCategoryCountrySeoFilterCondition> value) {
        if (value == null) {
            this.setNull("seoFilterConditions");
        }
        this.seoFilterConditions = value;
    }
}