package org.example.openmrs.testdata;

import org.example.openmrs.models.Identifier;
import org.example.openmrs.models.IdentifierType;
import org.example.openmrs.models.PatientData;

import java.util.List;

public final class PatientDataFactory {

    private PatientDataFactory() {}

    public static PatientData validPatient() {
        Identifier id = new Identifier(
                IdentifierType.OPEN_MRS_ID,
                true);

        return new PatientData(
                PersonDataFactory.validPerson(),
                List.of(id));
    }
}
