public class RiderList implements IRiderList {
    //Msmt10 File
    private LinkedList<IRider> riders;
    private int size;

    public RiderList() {
        this.riders = new LinkedList<>();
        this.size = 0;
    }
    
    public boolean add(IRider rider){
        if(riders.empty()){
            riders.insert(rider);
            size++;
            return true;
        }
        if(rider.getId() < riders.head.data.getId()){
            Node<IRider> newNode=new Node<>(rider);
            newNode.next=riders.head;
            riders.head=newNode;
            size++;
            return true;
        }
        else if(rider.getId() == riders.head.data.getId()){
            return false;
        }
        Node<IRider> prev=riders.head;
        while(prev.next!=null && prev.next.data.getId() < rider.getId()){
            prev=prev.next;
        }
        if (prev.next != null && prev.next.data.getId() == rider.getId()){
            return false;
        }
        Node<IRider> newNode=new Node<>(rider);
        newNode.next=prev.next;
        prev.next=newNode;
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
            return null;
        }
        riders.findFirst();
        while(!riders.last()){
            if(riders.retrieve().getName().equals(fullName)){
                match.insert(riders.retrieve());
            }
            riders.findFirst();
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
            if(riders.retrieve().getName().equals(homeCity)){
                riders.remove();
                size--;
                homeCityMatched++;
            }
            else{
                riders.findNext();
            }
        }
        if(riders.retrieve().getName().equals(homeCity)){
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