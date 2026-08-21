package org.example.openmrs.context;

import io.cucumber.spring.ScenarioScope;
import lombok.Setter;
import org.example.openmrs.models.PatientData;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;

@Setter
@Component
@ScenarioScope
public class PatientContext {

    private static final String NO_S_IS_AVAILABLE_IN_THE_CURRENT_SCENARIO = "No %s is available in the current scenario";

    private @Nullable PatientData patient;
    private @Nullable String uuid;
    private @Nullable String identifier;
    private @Nullable String identifierUuid;
    private @Nullable String identifierTypeUuid;

    public PatientData getPatient() {
        if (patient == null) {
            throw new IllegalStateException(
                    NO_S_IS_AVAILABLE_IN_THE_CURRENT_SCENARIO.formatted("patient"));
        }
        return patient;
    }

    public String getUuid() {
        if (uuid == null) {
            throw new IllegalStateException(
                    NO_S_IS_AVAILABLE_IN_THE_CURRENT_SCENARIO.formatted("patient UUID"));
        }
        return uuid;
    }

    public String getIdentifier() {
        if (identifier == null) {
            throw new IllegalStateException(
                    NO_S_IS_AVAILABLE_IN_THE_CURRENT_SCENARIO.formatted("patient identifier"));
        }
        return identifier;
    }

    public String getIdentifierUuid() {
        if (identifierUuid == null) {
            throw new IllegalStateException(
                    NO_S_IS_AVAILABLE_IN_THE_CURRENT_SCENARIO.formatted("patient identifier UUID"));
        }
        return identifierUuid;
    }

    public String getIdentifierTypeUuid() {
        if (identifierTypeUuid == null) {
            throw new IllegalStateException(
                    NO_S_IS_AVAILABLE_IN_THE_CURRENT_SCENARIO.formatted("patient identifier type UUID"));
        }
        return identifierTypeUuid;
    }
}
