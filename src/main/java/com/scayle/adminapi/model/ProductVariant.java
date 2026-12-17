package com.scayle.adminapi.model;

import java.util.List;
import java.util.Map;

import com.google.gson.annotations.SerializedName;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ProductVariant extends AbstractModel  {
    /**
    * ID assigned by SCAYLE.
    */
    @SerializedName("id")
    Integer id;

    /**
    * A key that uniquely identifies the variant of a product (usually an SKU) within the tenant's ecosystem.
    */
    @SerializedName("referenceKey")
    String referenceKey;

    /**
    * A list of merchant reference keys the variant belongs to.
    */
    @SerializedName("merchantReferenceKeys")
    List<String> merchantReferenceKeys;

    /**
    * An ean that refers to a product variant .
    */
    @SerializedName("ean")
    String ean;

    /**
    * A list of attributes attached to the product variant.
    */
    @SerializedName("attributes")
    List<Attribute> attributes;

    /**
    * A list of prices attached to the product variant.
    */
    @SerializedName("prices")
    List<ProductVariantPrice> prices;

    /**
    * The product variant stock information.
    */
    @SerializedName("stocks")
    List<ProductVariantStock> stocks;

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
    * Indicates whether the variant is composite.
    */
    @SerializedName("isComposite")
    Boolean isComposite;

    /**
    * A list of variants that belong to the composite variant.
All variants in the list must use the same identification method, either all use variantId or all use variantReferenceKey.
Empty arrays are allowed in responses.

    */
    @SerializedName("relatedVariants")
    List<RelatedProductVariant> relatedVariants;

}