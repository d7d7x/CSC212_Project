public class DriverList implements IDriverList {
    private LinkedList<IDriver> drivers;

    public DriverList() {
        drivers = new LinkedList<IDriver>();
    }

    public int size() { return drivers.size(); }



    public boolean add(IDriver driver){
            if (driver == null) {
                return false;}
                if(findById(driver.getId()) != null || findByVehiclePlate(driver.getVehiclePlate()) !=null)
                    return false;
               
                
                if(drivers.empty()){
                    drivers.insert(driver);
                    return true;}
                
                

                drivers.findFirst();
                while(true){
                    if(drivers.retrieve().compareTo(driver) > 0){
                        IDriver olIDriver = drivers.retrieve();
                        drivers.update(driver);
                        drivers.insert(olIDriver);

                        return  true;}  
                    if (drivers.last()){
                        drivers.insert(driver);
                        return true;    }
                    
                    drivers.findNext();     }
                
                } 





   
    public IDriver findById(int  driverId){
        if (drivers.empty()){return null;}


        drivers.findFirst();
       
        while (true){
            if(drivers.retrieve().getId() ==driverId){
                return drivers.retrieve();  }
            
            if(drivers.last())
                break;

            drivers.findNext(); }
            
            return null;    }

    
    public IDriver findByVehiclePlate(String vehicleId){
            if (drivers.empty()){return null;}

            drivers.findFirst();
         while(true){
            if(drivers.retrieve().getVehiclePlate().equals(vehicleId) ){
                return drivers.retrieve();  }
            
            if(drivers.last())
                break;

            drivers.findNext(); }
            
            return null;    }


    

    public LinkedList <IDriver> findByVehicleType( VehicleType vehicleType){
            LinkedList <IDriver> driverList = new LinkedList<IDriver>();
            if (drivers.empty()){return driverList;}
            
            drivers.findFirst();
            
            while(true){
                // vehicleType is an enum, so we can use == to compare
                if(drivers.retrieve().getVehicleType() == vehicleType ) {
                    driverList.insert(drivers.retrieve());
                }
                    

                if(drivers.last())
                    break;

                drivers.findNext();     }
                return driverList;    }

                
        
        


    
    public LinkedList <IDriver> findByName(String driverName){
            LinkedList <IDriver> driverList = new LinkedList<IDriver>();

            if (drivers.empty()){return driverList;}

            drivers.findFirst();

            while(true){
            if(drivers.retrieve().getName().equals(driverName)) {
                driverList.insert(drivers.retrieve());
            }
                

            if(drivers.last())
                break;

            drivers.findNext();     }
            return driverList;    }



    public LinkedList<IDriver> getAll(){
        LinkedList<IDriver> driverList = new LinkedList<IDriver>();    
        if (drivers.empty()){return driverList;}

            drivers.findFirst();

            while(true){   
            
                driverList.insert(drivers.retrieve());
            
                if(drivers.last())
                     break;

            drivers.findNext();     }
            return driverList;    }

    public boolean removeById(int driverId){
        
        if (drivers.empty()){return false;}
        
        drivers.findFirst();
        while(true){
            
            if(drivers.retrieve().getId() == driverId){
                drivers.remove();
                return true;  }
            if(drivers.last())
                break;
            
            drivers.findNext();
            }
            return false; 

        }




    public boolean removeByVehiclePlate(String vehiclePlate){
        if (drivers.empty()){return false;}
        
        drivers.findFirst();
        while(true){
            
            if(drivers.retrieve().getVehiclePlate().equals(vehiclePlate)){
                drivers.remove();
                return true;  }
            if(drivers.last())
                break;
            
            drivers.findNext();
            }
            return false;
    }
    




    public int removeByName(String fullName){
        if (drivers.empty()){return 0;}

        int count = 0;
        drivers.findFirst();
        while(true){

            if(drivers.retrieve().getName().equals(fullName)){
             drivers.remove();
             count++;
             if(drivers.empty())
                break;

            continue;}

            if(drivers.empty() ||drivers.last() )
                break;
            drivers.findNext();}
            return count;
}

    
    public int removeByVehicleType(VehicleType vehicleType){
        if (drivers.empty()){return 0;}

        int count = 0;
        drivers.findFirst();
        while(true){

            if(drivers.retrieve().getVehicleType() == vehicleType){
                drivers.remove();
                count++;
                if(drivers.empty())
                    break;
            continue;}

            if(drivers.last()|| drivers.empty())
                break;
            drivers.findNext();}
            return count;
    }

    //return the total number of drivers stored.
    





}
