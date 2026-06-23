package com.se.app.healthharbor.request.search;

public class DoctorSearchRequest {
    private String keywords;
    private String specialization;
    private Boolean supportsCovid19;

    public DoctorSearchRequest() {}

    public String getKeywords() {
        return keywords;
    }

    public Boolean getSupportsCovid19() {
        return supportsCovid19;
    }

    public void setSupportsCovid19(Boolean supportsCovid19) {
        this.supportsCovid19 = supportsCovid19;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return "DoctorSearchRequest [supportsCovid19=" + supportsCovid19 + ", keywords=" + keywords + ", specialization="
                + specialization + "]";
    }

    

}

