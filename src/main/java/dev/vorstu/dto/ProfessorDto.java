package dev.vorstu.dto;


public class ProfessorDto extends UserDto {

    private String fio;

    private String phone;

    public String getFio() { return fio; }
    public void setFio(String f) { this.fio = f; }
    public String getPhone() { return phone; }
    public void setPhone(String p) { this.phone = p; }
}