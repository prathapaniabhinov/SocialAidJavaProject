package com.socialaid.services;

import com.socialaid.entities.Scheme;

public class SchemeService {


// Array for scheme definitions
private static Scheme[] schemes = new Scheme[4];

static {

    schemes[0] = new Scheme("S1","Food Aid",50);
    schemes[1] = new Scheme("S2","Medical Support",20);
    schemes[2] = new Scheme("S3","Education Scholarship",10);
    schemes[3] = new Scheme("S4","Old Age Pension",30);

}

public static void showSchemes() {

    System.out.println("\n--- Available Schemes ---");

    for(int i=0;i<schemes.length;i++) {
        System.out.println(schemes[i]);
    }
}

// allocate scheme resource
public static void allocateScheme(int index){

    if(index >=0 && index < schemes.length){
        schemes[index].allocate();
    }

}


}
