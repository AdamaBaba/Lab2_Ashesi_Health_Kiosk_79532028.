// Adama Baba
// Ashesi health Kiosk
// 29/09/2025

import java.util.Locale;
import java.util.Scanner;
public class HealthKiosk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter service code (P/L/T/C)");
        char service = input.nextLine().charAt(0);

        // Task 1 Directing a participant to the designated desk(switch case handling)
        String desk = "";
        switch (service) {
            case 'p', 'P':
                desk = "Pharmacy";
                System.out.println("Go to:" + desk + " Desk");
                break;
            case 'l', 'L':
                desk = "Lab";
                System.out.println("Go to:" + desk + " Desk");
                break;
            case 't', 'T':
                desk = "Triage";
                System.out.println("Go to:" + desk + " Desk");
                break;
            case 'c', 'C':
                desk = "Counselling";
                System.out.println("Go to:" + desk + " Desk");
                break;
            default:
                System.out.println("Invalid service code");
        }

        // Task 2
        double bmi = 0;
        int roundBmi = 0;
        if (desk.equals("Triage")) {
            System.out.println("Enter the health metric: 1 for BMI, and 2 for Dosage and 3 for simple trig helper");
            int metric = input.nextInt();

            switch (metric) {
                case 1:
                    System.out.println("Enter your weight in kg");
                    double weight = input.nextDouble();
                    System.out.println("Enter your height in meters");
                    double height = input.nextDouble();
                    bmi = weight / Math.pow(height, 2);
                    roundBmi =  (int) (Math.round(bmi));
                    System.out.println("BMI: " + Math.round(bmi*10)/10.0);
                    if (bmi < 18.5)
                        System.out.println("Category: Underweight");
                    else if (bmi >= 18.5 && bmi <= 24.9)
                        System.out.println("Category: Normal");
                    else if (bmi >= 25.0 && bmi <= 29.9)
                        System.out.println("Category: Overweight ");
                    else if (bmi >= 30)
                        System.out.println("Category: Obese");
                    break;
                case 2:
                    System.out.println("Enter the required dosage in mg");
                    double dosage = input.nextDouble();
                    int tablets = (int) Math.ceil(dosage / 250);
                    System.out.println("Number of tablets: " + tablets);
                    break;
                case 3:
                    System.out.println("Enter an angle in degrees");
                    double angle = input.nextDouble();
                    double angleRad = Math.toRadians(angle);
                    double angleSin = Math.sin(angleRad);
                    double angleSinRound = (Math.round(angleSin * 1000) / 1000.0);
                    double angleCos = Math.cos(angleRad);
                    double angleCosRound = (Math.round(angleCos * 1000) / 1000.0);
                    System.out.println("Sin of angle :" + angleSinRound);
                    System.out.println("Cos of angle :" + angleCosRound);
            }
        }
        // Task 3 ID Sanity Check
        char randomCharacter = (char) (65 + (int) (Math.random() * (90 - 64)));
        int randomNumber1 = (int) (3 + Math.random() * 7);
        int randomNumber2 = (int) (3 + Math.random() * 7);
        int randomNumber3 = (int) (3 + Math.random() * 7);
        int randomNumber4 = (int) (3 + Math.random() * 7);
        String shortID = randomCharacter + "" + randomNumber1 + randomNumber2 + randomNumber3 + randomNumber4;
        System.out.println(shortID);
        if (shortID.length() == 5) {
            if (Character.isLetter(shortID.charAt(0))) {
                if (Character.isDigit(shortID.charAt(1))) {
                    if (Character.isDigit(shortID.charAt(2))) {
                        if (Character.isDigit(shortID.charAt(3))) {
                            if (Character.isDigit(shortID.charAt(4))) {
                            }
                        }
                    }
                }
                System.out.println("ID is okay");
            } else {
                System.out.println("Invalid ID");
            }
        }

        // Task 4
            System.out.println("Enter your firstname");
            String firstName = input.next();
            char firstLetter = firstName.toUpperCase().charAt(0);
            System.out.println("Base code: " + firstLetter);
            char shiftedLetter = (char) ('A' + (firstLetter - 'A' + 2) % 26);
            System.out.println("Shifted letter of base code: " + shiftedLetter);
            String last2CharID = shortID.substring(3);
            System.out.println("Last two charactrs for ID: " + last2CharID);
            String finalCode = shiftedLetter + "" + last2CharID + "-" + roundBmi;
            System.out.println("Display Code: " + finalCode);
        // Task 5
        switch (service){
            case 'p','P':
                System.out.println("PHARMACy" + "|" + " ID= " + shortID + "|" + "Code = " + finalCode);
                break;
            case 'l','L':
                System.out.println("LAB" + "|" + " ID= " + shortID + "|" + "Code = " + finalCode);
            case 't','T':
                System.out.println("TRIAGE" + "|" + " ID= " + shortID + "|" + "BMI = " + bmi + "Code = " + finalCode);
            case 'c','C':
                System.out.println("COUNSELLING" + "|" + " ID= " + shortID + "|" + "Code = " + finalCode);
        }

    }
}