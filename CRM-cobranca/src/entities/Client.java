package entities;

public class Client {
    private int id;
    private String cpf;
    private String name;
    private String phone;
    private String email;

    public Client() {

    }

    public Client(int id, String cpf, String name, String email, String phone) {
        this.id = id;
        this.cpf = cpf;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public Client(int id, String cpf, String name) {
        this.id = id;
        this.cpf = cpf;
        this.name = name;
    }

    public String getCpf() {
        return cpf;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String toString() {
        return "ID: " + getId() +
                " | Name: " + getName() +
                " | CPF: " + getCpf();
    }
}
