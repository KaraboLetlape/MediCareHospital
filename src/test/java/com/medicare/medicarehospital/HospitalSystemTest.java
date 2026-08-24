/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.medicare.medicarehospital;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class HospitalSystemTest {

    private HospitalSystem hospital;

    @BeforeEach
    public void setUp() {
        hospital = new HospitalSystem();
    }

    @Test
    public void testRegisterPatient() {

        Patient patient = new Patient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        boolean result = hospital.registerPatient(patient);

        assertTrue(result);
        assertEquals(1, hospital.getTotalRegisteredPatients());
    }

    @Test
    public void testSearchPatient() {

        Patient patient = new Patient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        Patient foundPatient = hospital.searchPatient("P001");

        assertNotNull(foundPatient);
        assertEquals("John", foundPatient.getFirstName());
    }

    @Test
    public void testUpdatePatient() {

        Patient patient = new Patient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        boolean result = hospital.updatePatient(
                "P001",
                "John",
                "Williams",
                31,
                "Male",
                "Migraine"
        );

        Patient updatedPatient = hospital.searchPatient("P001");

        assertTrue(result);
        assertEquals("Williams", updatedPatient.getLastName());
        assertEquals(31, updatedPatient.getAge());
        assertEquals("Migraine", updatedPatient.getMedicalCondition());
    }

    @Test
    public void testDeletePatient() {

        Patient patient = new Patient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        boolean result = hospital.deletePatient("P001");

        assertTrue(result);
        assertNull(hospital.searchPatient("P001"));
        assertEquals(0, hospital.getTotalRegisteredPatients());
    }

    @Test
    public void testPreventDuplicatePatientId() {

        Patient patient1 = new Patient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P001",
                "Sarah",
                "Jones",
                25,
                "Female",
                "Cold",
                PatientCategory.EMERGENCY
        );

        boolean firstResult = hospital.registerPatient(patient1);
        boolean secondResult = hospital.registerPatient(patient2);

        assertTrue(firstResult);
        assertFalse(secondResult);
        assertEquals(1, hospital.getTotalRegisteredPatients());
    }

    @Test
    public void testAllocateBed() {

        Inpatient patient = new Inpatient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Pneumonia",
                "NONE",
                "NONE"
        );

        hospital.registerPatient(patient);

        boolean result = hospital.allocateBed("P001", "B01");

        assertTrue(result);
        assertEquals("B01", patient.getBedNumber());
        assertEquals(1, hospital.getTotalOccupiedBeds());
    }

    @Test
    public void testReleaseBed() {

        Inpatient patient = new Inpatient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Pneumonia",
                "NONE",
                "NONE"
        );

        hospital.registerPatient(patient);
        hospital.allocateBed("P001", "B01");

        boolean result = hospital.releaseBed("B01");

        assertTrue(result);
        assertEquals("NONE", patient.getBedNumber());
        assertEquals(0, hospital.getTotalOccupiedBeds());
    }

    @Test
    public void testPreventAllocatingOccupiedBed() {

        Inpatient patient1 = new Inpatient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Pneumonia",
                "NONE",
                "NONE"
        );

        Inpatient patient2 = new Inpatient(
                "P002",
                "Sarah",
                "Jones",
                25,
                "Female",
                "Asthma",
                "NONE",
                "NONE"
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);

        boolean firstAllocation = hospital.allocateBed("P001", "B01");
        boolean secondAllocation = hospital.allocateBed("P002", "B01");

        assertTrue(firstAllocation);
        assertFalse(secondAllocation);
        assertEquals(1, hospital.getTotalOccupiedBeds());
    }

    @Test
    public void testPreventAllocationWhenAllBedsAreOccupied() {

        for (int i = 1; i <= 20; i++) {

            String patientId = String.format("P%03d", i);
            String bedNumber = String.format("B%02d", i);

            Inpatient patient = new Inpatient(
                    patientId,
                    "Patient",
                    "Test" + i,
                    30,
                    "Male",
                    "General Condition",
                    "NONE",
                    "NONE"
            );

            hospital.registerPatient(patient);
            assertTrue(hospital.allocateBed(patientId, bedNumber));
        }

        Inpatient extraPatient = new Inpatient(
                "P021",
                "Extra",
                "Patient",
                25,
                "Female",
                "Checkup",
                "NONE",
                "NONE"
        );

        hospital.registerPatient(extraPatient);

        boolean result = hospital.allocateBed("P021", "B01");

        assertFalse(result);
        assertEquals(20, hospital.getTotalOccupiedBeds());
        assertFalse(hospital.areBedsAvailable());
    }

    @Test
    public void testSortPatientsBySurname() {

        Patient patient1 = new Patient(
                "P003",
                "John",
                "Zulu",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P001",
                "Sarah",
                "Adams",
                25,
                "Female",
                "Cold",
                PatientCategory.OUTPATIENT
        );

        Patient patient3 = new Patient(
                "P002",
                "Mike",
                "Brown",
                40,
                "Male",
                "Fever",
                PatientCategory.EMERGENCY
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);
        hospital.registerPatient(patient3);

        hospital.sortPatientsBySurname();

        assertEquals(
                "Adams",
                hospital.getPatients().get(0).getLastName()
        );

        assertEquals(
                "Brown",
                hospital.getPatients().get(1).getLastName()
        );

        assertEquals(
                "Zulu",
                hospital.getPatients().get(2).getLastName()
        );
    }
}