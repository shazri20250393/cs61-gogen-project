package lk.gogen.backend.model;

import jakarta.persistence.Entity;

@Entity
public class Parent extends User {

    protected Parent() {
    }

    public Parent(String fullName, String email, String passwordHash) {
        super(fullName, email, passwordHash);
    }

    @Override
    public String getRole() {
        return "PARENT";
    }
}
