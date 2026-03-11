package com.socialaid.storage;

import java.io.*;
import com.socialaid.entities.Beneficiary;

public class BeneficiaryFileManager {

    private File file = new File("data/beneficiaries.csv");

    public void saveBeneficiary(Beneficiary b) throws IOException {

        if (!file.exists()) {
            file.createNewFile();
        }

        // Check duplicate Aadhaar
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        br.readLine(); // Skip header row

        while ((line = br.readLine()) != null) {

            String data[] = line.split(",");

            if (data.length > 2 && data[2].equals(b.getAadhaar())) {
                System.out.println("Duplicate Aadhaar! Record already exists.");
                br.close();
                return;
            }
        }

        br.close();

        // Append data
        BufferedOutputStream bos =
                new BufferedOutputStream(new FileOutputStream(file, true));

        String record =
                b.getId() + "," +
                b.getName() + "," +
                b.getAadhaar() + "," +
                b.getAge() + "," +
                b.getMonthlyIncome() + "," +
                b.getNeedType() + "\n";

        bos.write(record.getBytes());
        bos.close();

        System.out.println("Beneficiary saved to CSV file.");
    }
}
