package edu.course.lab04.project;

import java.util.Objects;
import java.util.UUID;

public final class StringID {
    private final String ID;

    public StringID() {
        this.ID = UUID.randomUUID().toString();
    }

//    GETTERS

    public String getID() {
        return ID;
    }

    // OVERRIDE

    @Override
    public String toString() {
        return ID;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        StringID stringID = (StringID) o;
        return Objects.equals(ID, stringID.ID);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(ID);
    }
}
