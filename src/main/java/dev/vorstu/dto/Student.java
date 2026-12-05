package dev.vorstu.dto;

import jakarta.persistence.*;

@Table(name="students")
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String fio;
    @Column(name="group_of_students")
    private String group;
    @Column(name="phone_number")
    private String phone;

    protected Student() {}

    public Student(String fio, String group, String phone) {
        this.fio = fio;
        this.group = group;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public String getFio() {
        return fio;
    }

    public String getGroup() {
        return group;
    }

    public String getPhone() {
        return phone;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFio(String fio) {
        this.fio = fio;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
