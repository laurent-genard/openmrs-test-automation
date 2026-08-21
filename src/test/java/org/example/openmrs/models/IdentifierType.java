package org.example.openmrs.models;

public enum IdentifierType {
    OPEN_MRS_ID("OpenMRS ID");

    public final String label;

    IdentifierType(String label) {
        this.label = label;
    }
}
