package lk.gogen.backend.model;

import jakarta.persistence.Entity;

@Entity
public class Teenager extends User {

    protected Teenager() {
    }

    public Teenager(String fullName, String email, String passwordHash) {
        super(fullName, email, passwordHash);
    }

    @Override
    public String getRole() {
        return "TEENAGER";
    }
}
