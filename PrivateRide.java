
public class PrivateRide extends Ride implements IPrivateRide {
	
	private IRider rider;
	
	public PrivateRide(int rideId, String pickupLocation, IDateTime pickupTime, IDateTime dropoffTime,
			String dropoffLocation, IDriver driver) {
		super(rideId, pickupLocation, pickupTime, dropoffTime, dropoffLocation, driver);
	}
	@Override
	public boolean hasRider(int riderId) {
		
		if (this.rider == null)
			return false;
		// they must have the same ID to return true
		return this.rider.getId() == riderId;
	}

	@Override
	public IRider getRider() {
		return rider;
	}
	@Override
	public void setRider(IRider rider) {
		this.rider = rider;
		
	}

	@Override
	public String toString() {
		String riderName = "No Rider";
		if (rider != null)
			riderName = rider.getName();
		return "PRIVATE " + super.toString() + " (Rider: " + riderName + ")";
	}

}
