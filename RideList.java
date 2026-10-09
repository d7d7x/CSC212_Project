
public class RideList implements IRideList{
	private LinkedList<IRide> rides;

	public RideList()
	{
		this.rides = new LinkedList<IRide>();
	}
	@Override
	public boolean addRide(IRide ride) 
	{
		if (ride == null)  
		    return false;
		
		if (rides.empty())
		{
			rides.insertFirst(ride);
			return true;
		}
		rides.findFirst();

		while (true)
		{

			if (ride.compareTo(rides.retrieve()) < 0) {

				// because we can't access the LinkedList 
				// what i did is to update the val in the current node
				// then insert a new node with the old data 
				// in short what i did is swap 
				IRide tmp = rides.retrieve();
				rides.update(ride);
				rides.insert(tmp);
				return true;
			}
			if (rides.last())
				break;
			rides.findNext();
		}
		// it will added to the last of the LinkedList
		rides.insert(ride);
		return true;
	}

	@Override
	public boolean removeRideById(int rideId) {
		if (rides.empty()) return false;
		rides.findFirst();
		while(true)
		{
			if (rides.retrieve().getRideId() == rideId)
			{
				rides.remove();
				return true;
			}
			if (rides.last())
				break;
			rides.findNext();
		}

		return false;

	}

	@Override
	public LinkedList<IRide> getAllAlphabetically() {
		return rides;
	}

	@Override
	public LinkedList<IRide> findByPickupLocation(String pickupLocation) {
		LinkedList<IRide> tmp = new LinkedList<IRide>();
		if (rides.empty()) return tmp;
		rides.findFirst();
		while (true)
		{
			String location = rides.retrieve().getPickupLocation();
			if (pickupLocation != null && location != null
			        && location.equals(pickupLocation)) {

				if (tmp.empty())
					tmp.insertFirst(rides.retrieve());
				else
					tmp.insert(rides.retrieve());
			}

			if (rides.last())
				break;
			rides.findNext();
		}
		return tmp;
	}

	@Override
	public LinkedList<IRide> findByRiderName(String riderFullName) {
		// empty linkedlist so we can add the results to it
		LinkedList<IRide> tmp = new LinkedList<IRide>();
		if (rides.empty()) return tmp;
		boolean match = false;
		rides.findFirst();

		while (true)
		{
			IRide currentride = rides.retrieve();


			// here we will see if it's private which has one rider
			if (currentride instanceof IPrivateRide)
			{
				IPrivateRide p = (IPrivateRide)currentride;
				IRider rider = p.getRider();
				if (rider != null && rider.getName() != null
				        && rider.getName().equals(riderFullName))
				{

					if (tmp.empty()) tmp.insertFirst(currentride);
					else tmp.insert(currentride);

				}
			}


			// here we will see if it's shared which has multiple riders
			else if (currentride instanceof ISharedRide)

			{
				ISharedRide sr = (ISharedRide)currentride;
				LinkedList<IRider> participants = sr.getParticipants();
				if (!participants.empty())
				{
					participants.findFirst();
					while (true)
					{
						IRider rider = participants.retrieve();
						if (rider != null && rider.getName() != null
						        && rider.getName().equals(riderFullName)) 
						{
							if (tmp.empty()) tmp.insertFirst(currentride);
							else tmp.insert(currentride);
							break; // if we don't put it, it will add the same rider again
						}
						if (participants.last())
							break;
						participants.findNext();
					}
				}
			}



			if (rides.last())
				break;
			rides.findNext();
		}
		return tmp;
	}

	@Override
	public int size() {
		return rides.size();
	}

}
