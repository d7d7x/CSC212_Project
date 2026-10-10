public class Driver extends Person implements IDriver {

    private String vehiclePlate;
    private VehicleType vehicleType ;
    /**
     * return the driver's vehicle plate number.
     */
   
   public Driver(int Id, String name, String phoneNumber,String vehiclePlate,VehicleType vehicleType ){
    super(Id,name,phoneNumber);
    setVehiclePlate(vehiclePlate);
    setVehicleType(vehicleType);
   }
   
   
   
   
    public String getVehiclePlate(){return vehiclePlate; }

   

   public void setVehiclePlate(String vehiclePlate){
    if(vehiclePlate == null ||! vehiclePlate.matches("[A-Z]{3}[0-9]{4}")){
        throw new  IllegalArgumentException("Invalid vehicle plate");}

        this.vehiclePlate = vehiclePlate;}
       
        

    //return the driver's vehicle type.
    public VehicleType getVehicleType()
    { 
        return vehicleType;
        
    }

    //Sets the driver's vehicle type.
    public void setVehicleType(VehicleType vehicleType) {
        if(vehicleType == null){
            throw new IllegalArgumentException("Vehicle type cannot be null");
            }
        this.vehicleType = vehicleType;      

    }

    /**
     * Compares this driver with another driver based on driver ID.
     * Returns a negative integer, zero, or a positive integer as this
     * driver's ID is less than, equal to, or greater than the other
     * driver's ID. This ordering must be consistent with equality by ID.
     */
    @Override
    public int compareTo(IDriver other){

        if (this.getId() > other.getId()  ){return 1;}
        else if (this.getId() == other.getId()){return 0;}
        else return -1;
    }

    @Override
    public String toString() {
        return "Person [Id: " + getId() + 
        ", name: " + getName() 
        + ", phoneNumber: " + getPhoneNumber() +
         ", vehiclePlate: " + getVehiclePlate() 
         +"Vehicle type: "+ getVehicleType() +"]" ;}
}
