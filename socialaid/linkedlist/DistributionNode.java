package com.socialaid.linkedlist;

public class DistributionNode {

    String beneficiaryId;
    String schemeName;
    String date;
    DistributionNode next;

    public DistributionNode(String beneficiaryId, String schemeName, String date) {
        this.beneficiaryId = beneficiaryId;
        this.schemeName = schemeName;
        this.date = date;
        this.next = null;
    }
}