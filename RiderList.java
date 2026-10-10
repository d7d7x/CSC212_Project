public class RiderList implements IRiderList {
    //Msmt10 File
    private LinkedList<IRider> riders;
    private int size;
    public RiderList(LinkedList<IRider> riders, int size) {
        this.riders = new LinkedList<>();
        this.size = size;
    }
    
    public boolean add(IRider rider){
        if(riders.empty){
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
        Node<IRider> newNode=Node<IRider>(rider);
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
    
}