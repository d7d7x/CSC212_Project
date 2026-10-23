
public class SharedRide extends Ride implements ISharedRide{
	private LinkedList<IRider> participants;
	
	public SharedRide(int rideId, String pickupLocation, IDateTime pickupTime, IDateTime dropoffTime,
			String dropoffLocation, IDriver driver) 
	{
		super(rideId, pickupLocation, pickupTime, dropoffTime, dropoffLocation, driver);
		this.participants = new LinkedList<IRider>();
	}


	@Override
	public boolean hasRider(int riderId) {
		
		if (participants.empty()) return false;
		participants.findFirst();
		while (true)
		{
			if (participants.retrieve().getId() == riderId)
				return true;
			if (participants.last()) 
				break;
			participants.findNext();
		}
		return false;
	}

	@Override
	public LinkedList<IRider> getParticipants() {
		return participants;
	}

	@Override
	public boolean addParticipant(IRider rider) {
		// to make sure it's not null also it's not duplicate
		if (rider == null || hasRider(rider.getId())) {
		    return false;
		}
		participants.insertFirst(rider);
		return true;

	}

	@Override
	public boolean removeParticipantById(int riderId) {
		if (participants.empty()) return false;
		participants.findFirst();
		while (true)
		{
			if (participants.retrieve().getId() == riderId)
			{
				participants.remove();
				return true;
			}
			if (participants.last()) 
				break;
			participants.findNext();
		}
		return false;
	}

	@Override
	public boolean isEmpty() {
		return  participants.empty();
	}

	@Override
	public String toString() {
		String names = "";
		if (!participants.empty()) {
			participants.findFirst();
			while (true) {
				names = names + participants.retrieve().getName();
				if (participants.last())
					break;
				names = names + ", ";
				participants.findNext();
			}
		}
		return "SHARED " + super.toString() + " (Riders: " + names + ")";
	}

}
