package com.se.app.healthharbor.request.search;

public class InsuranceProviderRequest {
    private String keywords;

    public InsuranceProviderRequest() {}

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    @Override
    public String toString() {
        return "InsuranceProviderRequest{" +
                "keywords='" + keywords + '\'' +
                '}';
    }
}

