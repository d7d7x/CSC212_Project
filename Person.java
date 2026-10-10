import java.util.LinkedList;

public abstract class Person implements IPerson {
    // Msmt10 File
    private int Id;
    private String name;
    private String phoneNumber;

    public Person(int Id, String name, String phoneNumber) {
        this.Id = Id;
        this.name = name;
        setPhoneNumber(phoneNumber);
    }

    // =======getters and setters========
    public int getId() {
        return Id;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            throw new IllegalArgumentException("Phone number cannot be null.");
        }
        if (phoneNumber.length() != 10) {
            throw new IllegalArgumentException("Phone number must be exactly 10 digits.");
        }
        if (phoneNumber.matches("\\d{10}")) {
            this.phoneNumber = phoneNumber;
        } else {
            throw new IllegalArgumentException("Phone number must contain only numeric characters.");
        }
    }

    public LinkedList<IRide> getRideHistory() {
        return null; // Placeholder implementation, should be overridden in subclasses
    }

    @Override
    public String toString() {
        return "Person{" +
                "Id=" + Id +
                ", name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}