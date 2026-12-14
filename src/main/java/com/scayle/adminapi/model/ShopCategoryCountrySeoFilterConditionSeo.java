package com.scayle.adminapi.model;

import java.util.List;
import java.util.Map;

import com.google.gson.annotations.SerializedName;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ShopCategoryCountrySeoFilterConditionSeo extends AbstractModel  {
    /**
    * The `<title>` used for the filtered shop category page. Mandatory.
    */
    @SerializedName("metaTitle")
    String metaTitle;

    public void setMetaTitle(String value) {
        if (value == null) {
            this.setNull("metaTitle");
        }
        this.metaTitle = value;
    }
    /**
    * The `<meta name="description">` used for the filtered shop category page. Mandatory.
    */
    @SerializedName("metaDescription")
    String metaDescription;

    public void setMetaDescription(String value) {
        if (value == null) {
            this.setNull("metaDescription");
        }
        this.metaDescription = value;
    }
    /**
    * Whether search engines are allowed to index the filtered shop category page. If false, `noindex` should be emitted.
    */
    @SerializedName("allowSearchEngineIndexing")
    Boolean allowSearchEngineIndexing;

    public void setAllowSearchEngineIndexing(Boolean value) {
        if (value == null) {
            this.setNull("allowSearchEngineIndexing");
        }
        this.allowSearchEngineIndexing = value;
    }
    /**
    * SEO headline rendered on the filtered shop category page. Mandatory.
    */
    @SerializedName("seoHeadline")
    String seoHeadline;

    public void setSeoHeadline(String value) {
        if (value == null) {
            this.setNull("seoHeadline");
        }
        this.seoHeadline = value;
    }
    /**
    * SEO description rendered on the filtered shop category page body. Mandatory.
    */
    @SerializedName("seoDescription")
    String seoDescription;

    public void setSeoDescription(String value) {
        if (value == null) {
            this.setNull("seoDescription");
        }
        this.seoDescription = value;
    }
    /**
    * Canonical URL for the filtered shop category page.
    */
    @SerializedName("canonicalUrl")
    String canonicalUrl;

    public void setCanonicalUrl(String value) {
        if (value == null) {
            this.setNull("canonicalUrl");
        }
        this.canonicalUrl = value;
    }
}