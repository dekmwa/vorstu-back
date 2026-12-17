package dev.vorstu.professor;

import dev.vorstu.user.AppUser;
import jakarta.persistence.*;

@Entity
@Table(name = "professors")
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fio;

    private String phone;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private AppUser user;

    public Professor() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFio() { return fio; }
    public void setFio(String fio) { this.fio = fio; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }
}