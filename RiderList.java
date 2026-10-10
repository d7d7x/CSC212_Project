public class RiderList implements IRiderList {
    //Msmt10 File
    private LinkedList<IRider> riders;
    private int size;

    public RiderList() {
        this.riders = new LinkedList<>();
        this.size = 0;
    }
    
    public boolean add(IRider rider) {
    if (rider == null) {
        return false;
    }

    if (riders.empty()) {
        riders.insert(rider);
        size++;
        return true;
    }

    riders.findFirst();

    if (rider.getId() == riders.retrieve().getId()) {
        return false;
    }

    if (rider.getId() < riders.retrieve().getId()) {
        riders.insertFirst(rider);
        size++;
        return true;
    }

    while (!riders.last()) {
        IRider previous = riders.retrieve();
        riders.findNext();

        if (rider.getId() == riders.retrieve().getId()) {
            return false;
        }

        if (rider.getId() < riders.retrieve().getId()) {
            riders.find(previous);
            riders.insert(rider);
            size++;
            return true;
        }
    }
    riders.insert(rider);
    size++;
    return true;
}

    public IRider findById(int riderId){
        if(riders.empty()){
            return null;
        }
        riders.findFirst();
        while(!riders.last()){
            if(riders.retrieve().getId()==riderId){
                return riders.retrieve();
            }
            else{
                riders.findNext();
            }
        }
        if(riders.retrieve().getId()==riderId){
            return riders.retrieve();
        }
        return null;
    }

    public LinkedList<IRider> findByName(String fullName) {
        LinkedList<IRider> match=new LinkedList<IRider>();
        if(riders.empty()) {
            return match;
        }
        riders.findFirst();
        while(!riders.last()){
            if(riders.retrieve().getName().equals(fullName)){
                match.insert(riders.retrieve());
            }
            riders.findNext();
        }
        if(riders.retrieve().getName().equals(fullName)){
            match.insert(riders.retrieve());
        }
        return match;
    }
    
    public IRider findByEmail(String email) {
        if(riders.empty()){
            return null;
        }
        riders.findFirst();
        while(!riders.last()){
            if(riders.retrieve().getEmail().equals(email)){
                return riders.retrieve();
            }
            else{
                riders.findNext();
            }
        }
        if(riders.retrieve().getEmail().equals(email)){
            return riders.retrieve();
        }
        return null;
    }

    public LinkedList<IRider> findByHomeCity(String homeCity){
        LinkedList<IRider> match=new LinkedList<>();
        if(riders.empty()){
            return match;
        }
        riders.findFirst();
        while(!riders.last()){
            if(riders.retrieve().getHomeCity().equals(homeCity)){
                match.insert(riders.retrieve());
            }
            riders.findNext();
        }
        if(riders.retrieve().getHomeCity().equals(homeCity)){
            match.insert(riders.retrieve());
        }
        return match;
    }

    public LinkedList<IRider> getAll(){
        return riders;
    }

    public boolean removeById(int riderId){
        if(riders.empty()){
            return false;
        }
        riders.findFirst();
        while(!riders.last()){
            if(riders.retrieve().getId()==riderId){
                riders.remove();
                size--;
                return true;
            }
            else{
                riders.findNext();
            }
        }
        if(riders.retrieve().getId()==riderId){
            riders.remove();
            size--;
            return true;
        }
        return false;
    }

    public boolean removeByEmail(String email){
        if(riders.empty()){
            return false;
        }
        riders.findFirst();
        while(!riders.last()){
            if(riders.retrieve().getEmail().equals(email)){
                riders.remove();
                size--;
                return true;
            }
            else{
                riders.findNext();
            }
        }
        if(riders.retrieve().getEmail().equals(email)){
            riders.remove();
            size--;
            return true;
        }
        return false;
    }

    public int removeByName(String fullName) {
        int nameMatched=0;
        if(riders.empty()){
            return nameMatched;
        }
        riders.findFirst();
        while (!riders.last()) {
            if(riders.retrieve().getName().equals(fullName)){
                riders.remove();
                size--;
                nameMatched++;
            }
            else{
                riders.findNext();
            }
        }
        if(riders.retrieve().getName().equals(fullName)){
            riders.remove();
            size--;
            nameMatched++;
        }
        return nameMatched;
    }

    public int removeByHomeCity(String homeCity){
        int homeCityMatched=0;
        if(riders.empty()){
            return homeCityMatched;
        }
        riders.findFirst();
        while (!riders.last()) {
            if(riders.retrieve().getHomeCity().equals(homeCity)){
                riders.remove();
                size--;
                homeCityMatched++;
            }
            else{
                riders.findNext();
            }
        }
        if(riders.retrieve().getHomeCity().equals(homeCity)){
            riders.remove();
            size--;
            homeCityMatched++;
        }
        return homeCityMatched;
    }

    public int size(){
        return size;
    }
}