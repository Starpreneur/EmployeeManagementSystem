package org.example.myapp.entities;

import javax.persistence.*;

@Entity
@Table
public class EmployeePermissions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="employee_id")
    private int employeeId;
    @Column(name="permission_id")
    private int permissionId;

    public int getEmployeeId() {
        return employeeId;
    }

    public int getPermissionId() {
        return permissionId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setPermissionId(int permissionId) {
        this.permissionId = permissionId;
    }

}
