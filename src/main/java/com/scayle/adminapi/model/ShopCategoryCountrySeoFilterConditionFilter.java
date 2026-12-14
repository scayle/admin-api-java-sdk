package com.scayle.adminapi.model;

import java.util.List;
import java.util.Map;

import com.google.gson.annotations.SerializedName;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ShopCategoryCountrySeoFilterConditionFilter extends AbstractModel  {
    /**
    * Name of a shared attribute group of level product, variant or master.
    */
    @SerializedName("name")
    String name;

    /**
    * One to 10 attribute names of the attribute group. Each value must exist in the attribute group.
    */
    @SerializedName("values")
    List<String> values;

}