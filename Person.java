public abstract class Person implements IPerson{
    //Msmt10 File
    private final int Id;
    private String name;
    private String phoneNumber;
    protected LinkedList<IRide> rideHistory;

    public Person(int Id, String name, String phoneNumber) {
        this.Id = Id;
        this.name = name;
        setPhoneNumber(phoneNumber);
        this.rideHistory = new LinkedList<>();
    }
    //=======getters & setters========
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
    public void setPhoneNumber(String phoneNumber){
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must be exactly 10 digits (numeric characters only).");
        }
        this.phoneNumber = phoneNumber;
    }

    public LinkedList<IRide> getRideHistory() {
        return rideHistory;
    }
    @Override
    public String toString() {
        return "Person [Id=" + Id + ", name=" + name + ", phoneNumber=" + phoneNumber + ", rideHistory=" + rideHistory + "]";
    }
}
