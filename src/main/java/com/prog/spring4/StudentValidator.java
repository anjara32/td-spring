package com.prog.spring4;

import org.springframework.stereotype.Component;

@Component
public class StudentValidator {

    /**
     * Vérifie si les attributs obligatoires ne sont ni nuls ni vides.
     */
    public boolean isValid(Student student) {
        return isNotNullOrEmpty(student.getReference()) &&
                isNotNullOrEmpty(student.getFirstName()) &&
                isNotNullOrEmpty(student.getLastName());
    }

    private boolean isNotNullOrEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
