package com.scayle.adminapi.model;

import java.util.List;
import java.util.Map;

import com.google.gson.annotations.SerializedName;

import lombok.Getter;
import lombok.Setter;

import com.scayle.adminapi.enums.PromotionChangedPromotionList;
import com.scayle.adminapi.enums.PromotionChangedPromotionAction;

@Getter
@Setter
public class PromotionChangedPromotion extends AbstractModel  {
    /**
    * Promotion id
    */
    @SerializedName("id")
    String id;

    /**
    * Promotion name
    */
    @SerializedName("name")
    String name;

    /**
    * Version stored by this save
    */
    @SerializedName("version")
    String version;

    /**
    * Which list of the picked promotion changed
    */
    @SerializedName("list")
    PromotionChangedPromotionList list;

    /**
    * Whether the saved promotion was added to or removed from that list
    */
    @SerializedName("action")
    PromotionChangedPromotionAction action;

    /**
    * Present only when this save changed the combine switch
    */
    @SerializedName("siblingPromotionsEnabled")
    Boolean siblingPromotionsEnabled;

}