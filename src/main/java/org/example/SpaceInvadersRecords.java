package org.example;

import java.util.Objects;

public class SpaceInvadersRecords {

    private final String name;
    private final int score;

    public SpaceInvadersRecords(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return score;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SpaceInvadersRecords person)) return false;
        return score == person.score && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, score);
    }
}
