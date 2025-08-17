package org.example.myapp.entities;

import javax.persistence.*;

@Entity
@Table(name="employee_image")
public class EmployeeImage {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_id")
    private int employeeId;

    @Column(name = "image_path")
    private String imagePath;

    public int getEmployeeId() {
        return employeeId;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

}
