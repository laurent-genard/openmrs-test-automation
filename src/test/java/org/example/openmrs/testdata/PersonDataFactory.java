package org.example.openmrs.testdata;

import org.example.openmrs.models.Gender;
import org.example.openmrs.models.PersonData;

import java.time.LocalDate;
import java.time.Month;
import java.util.UUID;

public final class PersonDataFactory {

    private PersonDataFactory() {}

    public static PersonData validPerson() {
        String uuid = UUID.randomUUID()
                .toString()
                .substring(4, 8);

        return new PersonData(
                "%s-gn".formatted(uuid),
                "%s-mn".formatted(uuid),
                "%s-fn".formatted(uuid),
                LocalDate.of(2000, Month.JANUARY, 1),
                null,
                Gender.MALE);
    }
}
