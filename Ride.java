
public abstract class Ride implements IRide  {
	

	@Override
	public int getRideId() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String getPickupLocation() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setPickupLocation(String pickupLocation) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public IDateTime getPickupTime() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public IDateTime getDropoffTime() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getDropoffLocation() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setDropoffLocation(String dropoffLocation) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public IDriver getDriver() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setDriver(IDriver driver) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean hasRider(int riderId) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int compareTo(IRide other) {
		// TODO Auto-generated method stub
		return 0;
	}

}
