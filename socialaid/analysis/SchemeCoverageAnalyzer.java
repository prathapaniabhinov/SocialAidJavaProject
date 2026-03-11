package com.socialaid.analysis;

import com.socialaid.entities.Beneficiary;

public class SchemeCoverageAnalyzer {


public static void analyzeCoverage(Beneficiary[] beneficiaries, int count, String scheme){

    int totalApplicants = 0;
    int eligible = 0;

    for(int i = 0; i < count; i++){

        if(beneficiaries[i].getNeedType().equalsIgnoreCase(scheme)){

            totalApplicants++;

            // rank based eligibility
            if(beneficiaries[i].getUrgency() >= 8){
                eligible++;
            }
        }
    }

    if(totalApplicants == 0){
        System.out.println("No applicants for " + scheme + " scheme.");
        return;
    }

    double efficiency = (eligible * 100.0) / totalApplicants;

    System.out.println("\n--- Scheme Coverage Analysis ---");
    System.out.println("Scheme: " + scheme);
    System.out.println("Total Applicants: " + totalApplicants);
    System.out.println("Eligible (High Priority): " + eligible);
    System.out.println("Coverage Efficiency: " + efficiency + "%");
}


}
