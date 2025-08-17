package org.example.myapp.Enums;

public enum LeaveStatus {
    PENDING(1),
    APPROVED(2),
    REJECTED(3),
    CANCELLED(4);

    private int id;

    LeaveStatus(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
