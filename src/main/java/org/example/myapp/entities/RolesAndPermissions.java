package org.example.myapp.entities;

import javax.persistence.*;

@Entity
@Table(name="roles_permissions")
public class RolesAndPermissions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="roles_id")
    private int rolesId;

    @Column(name="permissions_id")
    private int permissionsId;

    public int getRolesId() {
        return rolesId;
    }

    public int getPermissionsId() {
        return permissionsId;
    }

    public void setRolesId(int rolesId) {
        this.rolesId = rolesId;
    }

    public void setPermissionsId(int permissionsId) {
        this.permissionsId = permissionsId;
    }

}

