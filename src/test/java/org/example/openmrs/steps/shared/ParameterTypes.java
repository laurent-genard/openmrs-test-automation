package org.example.openmrs.steps.shared;

import io.cucumber.java.ParameterType;
import org.example.automation.utils.EnumUtil;
import org.example.openmrs.models.PersonField;

public class ParameterTypes {

    @ParameterType("name|birthdate or age|gender")
    public PersonField personField(String value) {
        return toEnum(PersonField.class, value);
    }

    private <T extends Enum<T>> T toEnum(Class<T> enumClass, String value) {
        String normalizedValue = value.replace(' ', '_');
        return EnumUtil.fromString(enumClass, normalizedValue);
    }
}
