public class Rider extends Person implements IRider {
    //Msmt10 File
    private String email;
    private String homeCity;

    public Rider(int Id, String name, String phoneNumber, String email, String homeCity){
        super(Id, name, phoneNumber);
        this.email=email;
        this.homeCity=homeCity;
    }
  
    //=========setters & getters===========
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getHomeCity(){
        return homeCity;
    }
    public void setHomeCity(String homeCity){
        this.homeCity=homeCity;
    }

    public int compareTo(IRider other){
        if(this.getId()==other.getId()){
            return 0;
        }
        else if(this.getId() > other.getId()){
            return 1;
        }
        else{
            return -1;
        }
    }

    @Override
    public String toString() {
        return "Rider [email=" + email + ", homeCity=" + homeCity + ", getId()=" + getId() + ", getName()=" + getName() + ", getPhoneNumber()=" + getPhoneNumber() + "]";
    }
}
