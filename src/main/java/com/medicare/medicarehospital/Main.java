/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.medicare.medicarehospital;

import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static HospitalSystem hospital = new HospitalSystem();

    public static void main(String[] args) {

        int choice;

        do {
            displayMenu();

            System.out.print("Enter your choice: ");
            choice = getIntInput();

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    searchPatient();
                    break;

                case 3:
                    updatePatient();
                    break;

                case 4:
                    deletePatient();
                    break;

                case 5:
                    hospital.displayAllPatients();
                    break;

                case 6:
                    allocateBed();
                    break;

                case 7:
                    releaseBed();
                    break;

                case 8:
                    hospital.displayWardLayout();
                    break;

                case 9:
                    hospital.displayAvailableBeds();
                    break;

                case 10:
                    hospital.displayOccupiedBeds();
                    break;

                case 11:
                    hospital.displayReport();
                    break;

                case 12:
                    sortPatients();
                    break;

                case 0:
                    System.out.println("\nThank you for using MediCare Hospital System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        scanner.close();
    }

    public static void displayMenu() {

        System.out.println("\n========================================");
        System.out.println(" MEDICARE HOSPITAL ADMISSION SYSTEM");
        System.out.println("========================================");

        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients");

        System.out.println("\n--- BED MANAGEMENT ---");
        System.out.println("6. Allocate Bed");
        System.out.println("7. Release Bed");
        System.out.println("8. Display Ward Layout");
        System.out.println("9. Display Available Beds");
        System.out.println("10. Display Occupied Beds");

        System.out.println("\n--- REPORTS ---");
        System.out.println("11. Display Ward Report");

        System.out.println("\n--- SORTING ---");
        System.out.println("12. Sort Patients");

        System.out.println("\n0. Exit");
        System.out.println("========================================");
    }

    public static void registerPatient() {

        System.out.println("\n--- REGISTER PATIENT ---");

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = getIntInput();

        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();

        System.out.print("Enter Medical Condition: ");
        String medicalCondition = scanner.nextLine();

        System.out.println("\nPatient Category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");

        System.out.print("Choose category: ");
        int categoryChoice = getIntInput();

        Patient patient;

        switch (categoryChoice) {

            case 1:

                patient = new Inpatient(
                        patientId,
                        firstName,
                        lastName,
                        age,
                        gender,
                        medicalCondition,
                        "NONE",
                        "NONE"
                );
                break;

            case 2:

                patient = new Patient(
                        patientId,
                        firstName,
                        lastName,
                        age,
                        gender,
                        medicalCondition,
                        PatientCategory.OUTPATIENT
                );
                break;

            case 3:

                patient = new Patient(
                        patientId,
                        firstName,
                        lastName,
                        age,
                        gender,
                        medicalCondition,
                        PatientCategory.EMERGENCY
                );
                break;

            default:
                System.out.println("Invalid category.");
                return;
        }

        if (hospital.registerPatient(patient)) {
            System.out.println("Patient registered successfully.");
        } else {
            System.out.println("Registration failed. Patient ID may already exist.");
        }
    }

    public static void searchPatient() {

        System.out.println("\n--- SEARCH PATIENT ---");

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();

        Patient patient = hospital.searchPatient(patientId);

        if (patient != null) {
            patient.displayDetails();
        } else {
            System.out.println("Patient not found.");
        }
    }

    public static void updatePatient() {

        System.out.println("\n--- UPDATE PATIENT ---");

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();

        Patient patient = hospital.searchPatient(patientId);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.print("Enter New First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter New Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter New Age: ");
        int age = getIntInput();

        System.out.print("Enter New Gender: ");
        String gender = scanner.nextLine();

        System.out.print("Enter New Medical Condition: ");
        String medicalCondition = scanner.nextLine();

        if (hospital.updatePatient(
                patientId,
                firstName,
                lastName,
                age,
                gender,
                medicalCondition)) {

            System.out.println("Patient updated successfully.");

        } else {
            System.out.println("Patient could not be updated.");
        }
    }

    public static void deletePatient() {

        System.out.println("\n--- DELETE PATIENT ---");

        System.out.print("Enter Patient ID: ");
        String patientId = scanner.nextLine();

        Patient patient = hospital.searchPatient(patientId);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        // If the patient is an inpatient, release their bed first
        if (patient instanceof Inpatient) {

            Inpatient inpatient = (Inpatient) patient;

            if (!inpatient.getBedNumber().equals("NONE")) {
                hospital.releaseBed(inpatient.getBedNumber());
            }
        }

        if (hospital.deletePatient(patientId)) {
            System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient could not be deleted.");
        }
    }

    public static void allocateBed() {

        System.out.println("\n--- ALLOCATE BED ---");

        System.out.print("Enter Inpatient ID: ");
        String patientId = scanner.nextLine();

        System.out.print("Enter Bed Number (B01 - B20): ");
        String bedNumber = scanner.nextLine();

        if (hospital.allocateBed(patientId, bedNumber)) {
            System.out.println("Bed allocated successfully.");
        } else {
            System.out.println(
                    "Bed allocation failed. Check that the patient is an "
                    + "inpatient, the bed is available, and the bed number is valid."
            );
        }
    }

    public static void releaseBed() {

        System.out.println("\n--- RELEASE BED ---");

        System.out.print("Enter Bed Number: ");
        String bedNumber = scanner.nextLine();

        if (hospital.releaseBed(bedNumber)) {
            System.out.println("Bed released successfully.");
        } else {
            System.out.println("Bed release failed. The bed may already be empty.");
        }
    }

    public static void sortPatients() {

        System.out.println("\n--- SORT PATIENTS ---");
        System.out.println("1. Sort by Surname");
        System.out.println("2. Sort by Patient ID");

        System.out.print("Enter your choice: ");
        int choice = getIntInput();

        switch (choice) {

            case 1:
                hospital.sortPatientsBySurname();
                System.out.println("Patients sorted by surname.");
                hospital.displayAllPatients();
                break;

            case 2:
                hospital.sortPatientsByPatientId();
                System.out.println("Patients sorted by Patient ID.");
                hospital.displayAllPatients();
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }

    // Handles integer input safely
    public static int getIntInput() {

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
            System.out.print("Enter again: ");
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }
}