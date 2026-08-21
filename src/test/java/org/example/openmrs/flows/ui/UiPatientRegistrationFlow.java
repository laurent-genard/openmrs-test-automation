package org.example.openmrs.flows.ui;

import org.example.openmrs.models.PatientData;
import org.example.openmrs.pages.CreatePatientPage;
import org.springframework.stereotype.Component;

@Component
public class UiPatientRegistrationFlow {

    private final UiPersonCreationFlow uiPersonCreationFlow;
    private final CreatePatientPage createPatientPage;

    public UiPatientRegistrationFlow(
            UiPersonCreationFlow uiPersonCreationFlow,
            CreatePatientPage createPatientPage
    ) {
        this.uiPersonCreationFlow = uiPersonCreationFlow;
        this.createPatientPage = createPatientPage;
    }

    public void registerPatient(PatientData patient) {
        uiPersonCreationFlow.createPerson(patient.person());
        createPatientPage.createPatient(patient);
    }
}
