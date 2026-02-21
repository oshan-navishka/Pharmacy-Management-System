package lk.ijse.dto;

public class Patient {
    private int id;
    private String name;
    private String contact;

    public Patient() {}

    public Patient(int id, String name, String contact) {
        this.id = id;
        this.name = name;
        this.contact = contact;
    }

    public Patient(String name, String contact) {
        this.name = name;
        this.contact = contact;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    @Override
    public String toString() {
        return "Patient[ID=" + id + ", Name=" + name + ", Contact=" + contact + "]";
    }
}