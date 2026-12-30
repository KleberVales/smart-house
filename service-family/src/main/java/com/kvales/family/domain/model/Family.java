package com.kvales.family.domain.model;

import com.kvales.family.domain.exception.InvalidFamilyException;

import lombok.Getter;

import java.time.LocalDate;

@Getter
public class Family {


    private Long id;
    private String name;
    private String email;
    private String phone;
    private Relationship relationship;
    private LocalDate birthDate;


    public Family(
            String name,
            String email,
            String phone,
            Relationship relationship,
            LocalDate birthDate) {

        this.name = validateName(name);
        this.email = validateEmail(email);
        this.phone = validatePhone(phone);
        this.relationship = validateRelationship(relationship);
        this.birthDate = validateBirthDate(birthDate);
    }


    private String validateName(String name) {

        if (name == null || name.isBlank()) {
            throw new InvalidFamilyException("Name is required.");
        }

        name = name.trim();

        if (name.length() < 3 || name.length() > 100) {
            throw new InvalidFamilyException(
                    "Name must contain between 3 and 100 characters."
            );
        }

        if (!name.matches("^[\\p{L}\\p{M}]+(?:[ '\\-][\\p{L}\\p{M}]+)*$")) {
            throw new InvalidFamilyException("Name contains invalid characters.");
        }

        return name;
    }

    private String validateEmail(String email) {

        if (email == null || email.isBlank()) {
            throw new InvalidFamilyException("Email is required.");
        }

        email = email.trim();

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new InvalidFamilyException("Invalid email format.");
        }

        return email.toLowerCase();
    }

    private String validatePhone(String phone) {

        if (phone == null || phone.isBlank()) {
            throw new InvalidFamilyException("Phone is required.");
        }

        String digits = phone.replaceAll("\\D", "");

        // Brazilian phone: DDD + 8-digit landline or 9-digit mobile.
        if (!digits.matches("^[1-9]{2}(?:[2-5]\\d{7}|9\\d{8})$")) {
            throw new InvalidFamilyException("Invalid Brazilian phone number.");
        }

        return digits;
    }

    private Relationship validateRelationship(Relationship relationship) {

        if (relationship == null) {
            throw new InvalidFamilyException("Relationship is required.");
        }

        return relationship;
    }

    private LocalDate validateBirthDate(LocalDate birthDate) {

        if (birthDate == null) {
            throw new InvalidFamilyException("Birth date is required.");
        }

        if (birthDate.isAfter(LocalDate.now())) {
            throw new InvalidFamilyException(
                    "Birth date cannot be in the future."
            );
        }

        return birthDate;
    }


}
