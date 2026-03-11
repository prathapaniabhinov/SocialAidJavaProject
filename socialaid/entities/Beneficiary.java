package com.socialaid.entities;

public class Beneficiary {

    private String id;
    private String name;
    private String aadhaar;
    private String needType;
    private String category;

    private int age;
    private int urgency;

    private double monthlyIncome;

    public Beneficiary(String id, String name, String aadhaar, int age, double monthlyIncome, String needType) {

        this.id = id;
        this.name = name;
        this.aadhaar = aadhaar;
        this.age = age;
        this.monthlyIncome = monthlyIncome;
        this.needType = needType;

        this.category = classifyCategory(age, monthlyIncome);
        this.urgency = calculateUrgency(needType);
    }

    private String classifyCategory(int age, double income) {

        if (age <= 17)
            return "CHILD";

        if (age >= 60)
            return "SENIOR";

        if (income < 8000)
            return "POOR_ADULT";

        return "GENERAL";
    }

    private int calculateUrgency(String needType) {

        switch (needType) {

            case "Medical":
                return 10;

            case "Food":
                return 8;

            case "Education":
                return 5;

            case "Pension":
                return 3;

            default:
                return 1;
        }
    }

    // Getters

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAadhaar() {
        return aadhaar;
    }

    public String getNeedType() {
        return needType;
    }

    public String getCategory() {
        return category;
    }

    public int getUrgency() {
        return urgency;
    }
    public int getAge() {
        return age;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public String toString() {

        return "[ID:" + id + "] " +
                name + " | Aadhaar: " + aadhaar +
                " | " + category +
                " | " + needType +
                " | Urgency:" + urgency;
    }

}
