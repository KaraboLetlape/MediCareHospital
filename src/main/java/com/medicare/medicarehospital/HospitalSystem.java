/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
package com.medicare.medicarehospital;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HospitalSystem {

    private List<Patient> patients;
    private Inpatient[] beds;

    private static final int TOTAL_BEDS = 20;

    public HospitalSystem() {
        patients = new ArrayList<>();
        beds = new Inpatient[TOTAL_BEDS];
    }

    // Register a new patient
    public boolean registerPatient(Patient patient) {

        if (patient == null) {
            return false;
        }

        // Prevent duplicate Patient IDs
        if (searchPatient(patient.getPatientId()) != null) {
            return false;
        }

        patients.add(patient);
        return true;
    }

    // Search for a patient using Patient ID
    public Patient searchPatient(String patientId) {

        for (Patient patient : patients) {
            if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                return patient;
            }
        }

        return null;
    }

    // Update patient information
    public boolean updatePatient(String patientId,
                                 String firstName,
                                 String lastName,
                                 int age,
                                 String gender,
                                 String medicalCondition) {

        Patient patient = searchPatient(patientId);

        if (patient == null) {
            return false;
        }

        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setMedicalCondition(medicalCondition);

        return true;
    }

    // Delete a patient
    public boolean deletePatient(String patientId) {

        Patient patient = searchPatient(patientId);

        if (patient == null) {
            return false;
        }

        patients.remove(patient);
        return true;
    }

    // Display all registered patients
    public void displayAllPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients are registered.");
            return;
        }

        System.out.println("\n========== ALL PATIENTS ==========");

        for (Patient patient : patients) {
            patient.displayDetails();
        }
    }

    // Get total number of registered patients
    public int getTotalRegisteredPatients() {
        return patients.size();
    }

    // Get patient list
    public List<Patient> getPatients() {
        return patients;
    }

    // Convert an array index into a bed number
    private String getBedNumber(int index) {
        return String.format("B%02d", index + 1);
    }

    // Allocate a bed to an inpatient
    public boolean allocateBed(String patientId, String bedNumber) {

        Patient patient = searchPatient(patientId);

        // Check if patient exists
        if (patient == null) {
            return false;
        }

        // Only inpatients may receive beds
        if (!(patient instanceof Inpatient)) {
            return false;
        }

        // Check if any beds are available
        if (!areBedsAvailable()) {
            return false;
        }

        Inpatient inpatient = (Inpatient) patient;

        int bedIndex;

        try {
            bedNumber = bedNumber.toUpperCase();
            bedIndex = Integer.parseInt(
                    bedNumber.substring(1)
            ) - 1;
        } catch (Exception e) {
            return false;
        }

        // Check that the bed number is valid
        if (bedIndex < 0 || bedIndex >= TOTAL_BEDS) {
            return false;
        }

        // Prevent allocating an occupied bed
        if (beds[bedIndex] != null) {
            return false;
        }

        // Each inpatient may only occupy one bed
        if (!inpatient.getBedNumber().equals("NONE")) {
            return false;
        }

        beds[bedIndex] = inpatient;

        inpatient.setWardNumber("Ward 1");
        inpatient.setBedNumber(getBedNumber(bedIndex));

        return true;
    }

    // Release a bed
    public boolean releaseBed(String bedNumber) {

        int bedIndex;

        try {
            bedNumber = bedNumber.toUpperCase();
            bedIndex = Integer.parseInt(
                    bedNumber.substring(1)
            ) - 1;
        } catch (Exception e) {
            return false;
        }

        // Check that the bed number is valid
        if (bedIndex < 0 || bedIndex >= TOTAL_BEDS) {
            return false;
        }

        // Check if the bed is empty
        if (beds[bedIndex] == null) {
            return false;
        }

        Inpatient patient = beds[bedIndex];

        // Remove the patient from the bed
        beds[bedIndex] = null;

        // Reset inpatient information
        patient.setWardNumber("NONE");
        patient.setBedNumber("NONE");

        return true;
    }

    // Check if there are available beds
    public boolean areBedsAvailable() {

        for (Inpatient bed : beds) {
            if (bed == null) {
                return true;
            }
        }

        return false;
    }

    // Display the 4 x 5 ward layout
    public void displayWardLayout() {

        System.out.println("\n========== WARD LAYOUT ==========");

        for (int i = 0; i < TOTAL_BEDS; i++) {

            String bedNumber = getBedNumber(i);

            if (beds[i] == null) {
                System.out.print(
                        "[" + bedNumber + ": AVAILABLE] "
                );
            } else {
                System.out.print(
                        "[" + bedNumber + ": OCCUPIED] "
                );
            }

            // New row after every 5 beds
            if ((i + 1) % 5 == 0) {
                System.out.println();
            }
        }
    }

    // Display all available beds
    public void displayAvailableBeds() {

        System.out.println("\n========== AVAILABLE BEDS ==========");

        boolean found = false;

        for (int i = 0; i < TOTAL_BEDS; i++) {
            if (beds[i] == null) {
                System.out.print(getBedNumber(i) + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No beds are available.");
        } else {
            System.out.println();
        }
    }

    // Display all occupied beds
    public void displayOccupiedBeds() {

        System.out.println("\n========== OCCUPIED BEDS ==========");

        boolean found = false;

        for (int i = 0; i < TOTAL_BEDS; i++) {

            if (beds[i] != null) {

                Inpatient patient = beds[i];

                System.out.println(
                        getBedNumber(i)
                        + " - "
                        + patient.getPatientId()
                        + " - "
                        + patient.getFirstName()
                        + " "
                        + patient.getLastName()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No beds are occupied.");
        }
    }

    // Get the total number of occupied beds
    public int getTotalOccupiedBeds() {

        int occupied = 0;

        for (Inpatient bed : beds) {
            if (bed != null) {
                occupied++;
            }
        }

        return occupied;
    }

    // Get the total number of available beds
    public int getTotalAvailableBeds() {
        return TOTAL_BEDS - getTotalOccupiedBeds();
    }

    // Calculate ward occupancy percentage
    public double getOccupancyPercentage() {

        return ((double) getTotalOccupiedBeds()
                / TOTAL_BEDS) * 100;
    }

    // Display the ward report
    public void displayReport() {

        System.out.println("\n======================================");
        System.out.println("       MEDICARE WARD REPORT");
        System.out.println("======================================");

        System.out.println(
                "Total Registered Patients: "
                + getTotalRegisteredPatients()
        );

        System.out.println(
                "Total Occupied Beds: "
                + getTotalOccupiedBeds()
        );

        System.out.println(
                "Total Available Beds: "
                + getTotalAvailableBeds()
        );

        System.out.printf(
                "Ward Occupancy: %.2f%%%n",
                getOccupancyPercentage()
        );

        System.out.println("======================================");
    }

    // Sort patients alphabetically by surname
    public void sortPatientsBySurname() {

        patients.sort(
                Comparator.comparing(
                        Patient::getLastName,
                        String.CASE_INSENSITIVE_ORDER
                )
        );
    }

    // Sort patients by Patient ID
    public void sortPatientsByPatientId() {

        patients.sort(
                Comparator.comparing(
                        Patient::getPatientId,
                        String.CASE_INSENSITIVE_ORDER
                )
        );
    }
}