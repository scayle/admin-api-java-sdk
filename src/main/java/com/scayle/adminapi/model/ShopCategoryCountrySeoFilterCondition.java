package com.scayle.adminapi.model;

import java.util.List;
import java.util.Map;

import com.google.gson.annotations.SerializedName;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ShopCategoryCountrySeoFilterCondition extends AbstractModel  {
    /**
    * The filters of the condition, one to 5. Each attribute group may appear only once per condition.

    */
    @SerializedName("filters")
    List<ShopCategoryCountrySeoFilterConditionFilter> filters;

    /**
    * 
    */
    @SerializedName("seo")
    ShopCategoryCountrySeoFilterConditionSeo seo;

}