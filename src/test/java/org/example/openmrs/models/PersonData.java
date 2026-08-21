package org.example.openmrs.models;

import lombok.Builder;
import org.jspecify.annotations.Nullable;

import java.time.LocalDate;

@Builder(toBuilder = true)
public record PersonData(
        @Nullable String givenName,
        @Nullable String middleName,
        @Nullable String familyName,
        @Nullable LocalDate birthdate,
        @Nullable Integer age,
        @Nullable Gender gender) {

    public @Nullable String personName() {
        if (givenName == null && middleName == null && familyName == null) {
            return null;
        }
        return "%s %s %s".formatted(
                valueOrEmpty(givenName),
                valueOrEmpty(middleName),
                valueOrEmpty(familyName));
    }

    public PersonData without(PersonField field) {
        var builder = toBuilder();
        switch (field) {
            case NAME -> builder
                    .givenName(null)
                    .middleName(null)
                    .familyName(null);
            case BIRTHDATE_OR_AGE -> builder
                    .birthdate(null)
                    .age(null);
            case GENDER -> builder
                    .gender(null);
        }
        return builder.build();
    }

    private String valueOrEmpty(@Nullable String value) {
        return value == null ? "" : value;
    }
}
