package org.example;

import java.util.ArrayList;
import java.util.List;

public class ArcadeData {
    private final ArrayList<SpaceInvadersRecords> records;

    public ArcadeData(SpaceInvadersRecords... records) {
        this.records = new ArrayList<>(List.of(records));
    }

    public SpaceInvadersRecords getRecordByIndex(int i) {
        try {
            return this.records.get(i);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Error: ArrayIndexOutOfBoundsException caught!");
            System.err.println("Caused by: " + e.getMessage());
            return null;
        }
    }
}
