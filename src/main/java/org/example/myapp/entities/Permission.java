package org.example.myapp.entities;

import javax.persistence.*;

@Entity
@Table(name="permissions")
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="permission_id")
    private int permissionsId;

    @Column(name="permission_name")
    private String permissionName;

    public int getPermissionsId() {
        return permissionsId;
    }

    public String getPermissionName() {
        return permissionName;
    }

    public void setPermissionsId(int permissionsId) {
        this.permissionsId = permissionsId;
    }

    public void setPermissionName(String permissionName) {
        this.permissionName = permissionName;
    }

}
