package com.socialaid.entities;

public class Scheme {


private String schemeId;
private String schemeName;
private int capacity;   // how many beneficiaries can receive this scheme

public Scheme(String schemeId, String schemeName, int capacity) {
    this.schemeId = schemeId;
    this.schemeName = schemeName;
    this.capacity = capacity;
}

public String getSchemeId() {
    return schemeId;
}

public String getSchemeName() {
    return schemeName;
}

public int getCapacity() {
    return capacity;
}

// reduce capacity when aid is given
public void allocate() {
    if(capacity > 0) {
        capacity--;
    }
}

public String toString() {

    if(capacity == 0) {
        return schemeId + " - " + schemeName + " | FULL";
    }

    return schemeId + " - " + schemeName + " | Available: " + capacity;
}


}
