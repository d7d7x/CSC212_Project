import java.io.BufferedReader;
import java.io.FileReader;
public class RideSharingSystem implements IRideSharingSystem {



	private IRiderList riders;
	private IDriverList drivers;
	private IRideList rides;
	private int nextRideId;

	public RideSharingSystem() {
		riders  = new RiderList();  
		drivers = new DriverList();  
		rides   = new RideList();    
		nextRideId = 1;
	}

	//my Helper methods:
	private boolean overlaps(IDateTime start1, IDateTime end1, IDateTime start2, IDateTime end2) {
		return start1.compareTo(end2) < 0 && start2.compareTo(end1) < 0;
	}

	private IDateTime parseDate(String dateStr) {
		// datesStr example "12/25/2026 14:30" i will need to split it
		String[] parts = dateStr.split(" "); // here i have to parts first is 12/25/2026 second is 14:30
		String[] Fpart = parts[0].split("/"); // i have 3 numbers in string form
		String[] Spart = parts[1].split(":"); // i have 2 numbers here 14 and 30 in string form
		int month = Integer.parseInt(Fpart[0]); // form "12" to 12 in integer
		int day = Integer.parseInt(Fpart[1]);
		int year = Integer.parseInt(Fpart[2]);
		int hour = Integer.parseInt(Spart[0]);
		int minute = Integer.parseInt(Spart[1]);
		return new DateTime(year, month, day, hour, minute);
	}

	@Override
	public boolean loadRidersFromCSV(String ridersFilePath) {
		try {
			BufferedReader br = new BufferedReader(new FileReader(ridersFilePath));
			String line = br.readLine();
			boolean allLoaded = true;

			while (line != null) {
				if (!line.trim().isEmpty()) {
					try {
						String[] p = line.split(",");
						int id = Integer.parseInt(p[0].trim());
						String name = p[1].trim();
						String email = p[2].trim();
						String phone = p[3].trim();
						String city = p[4].trim();

						Rider rider = new Rider(id, name, phone, email, city);
						if (!addRider(rider)) {
							allLoaded = false;
						}
					} catch (Exception e) {
						allLoaded = false;
					}
				}
				line = br.readLine();
			}

			br.close();
			return allLoaded;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
public boolean loadDriversFromCSV(String driversFilePath) {
    try (BufferedReader br =
            new BufferedReader(new FileReader(driversFilePath))) {

        String line;
        boolean allLoaded = true;

        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) {
                continue;
            }

            String[] fields = line.split(",", -1); // -1 to include trailing empty strings

            if (fields.length != 5) {
                allLoaded = false;
                continue;
            }

            try {
                int id = Integer.parseInt(fields[0].trim()); //trim to remove any leading/trailing whitespace
                String name = fields[1].trim();
                String phone = fields[2].trim();
                String plate = fields[3].trim();
                VehicleType type =
                        VehicleType.valueOf(fields[4].trim());

                Driver driver = new Driver(id, name, phone, plate, type);

                if (!addDriver(driver)) {
                    allLoaded = false;
                }
            } catch (IllegalArgumentException e) {
                allLoaded = false;
            }
        }

        return allLoaded;
    } catch (java.io.IOException | IllegalArgumentException e) {
        return false;
    }
}

	@Override
	public boolean loadRidesFromCSV(String ridesFilePath) {
		try {
			BufferedReader br = new BufferedReader(new FileReader(ridesFilePath));
			String line = br.readLine();
			boolean allLoaded = true;

			while (line != null) {
				// it will skips empty lines
				if (line.trim().isEmpty()) {
					line = br.readLine();
					continue;
				}

				try {
					String[] p = line.split(",");

					String type       = p[0].trim();
					String pickupLoc  = p[1].trim();
					IDateTime pickup  = parseDate(p[2].trim());
					IDateTime dropoff = parseDate(p[3].trim());
					String dropoffLoc = p[4].trim();
					int driverId      = Integer.parseInt(p[5].trim());


					String[] riderStrings = p[6].trim().split(";");
					int[] riderIds = new int[riderStrings.length];
					for (int i = 0; i < riderStrings.length; i++)
						riderIds[i] = Integer.parseInt(riderStrings[i].trim());


					boolean scheduled = false;

					if ("PRIVATE".equalsIgnoreCase(type))
					{
						if (riderIds.length == 1)
						{
							scheduled = schedulePrivateRide(
									pickupLoc, pickup, dropoff, dropoffLoc, riderIds[0], driverId);
						}
					}
					else if ("SHARED".equalsIgnoreCase(type))
					{

						scheduled = scheduleSharedRide(
								pickupLoc, pickup, dropoff, dropoffLoc, riderIds, driverId);
					}

					if (!scheduled)
					{
						allLoaded = false;
					}
				} catch (Exception e) {
					allLoaded = false;
				}


				line = br.readLine();

			}
			br.close();
			return allLoaded;
		} catch (Exception e) {
			return false; 
		}
	}

	@Override
	public boolean addRider(IRider rider) {
		if (rider == null || riders.findByEmail(rider.getEmail()) != null) {
			return false;
		}
		return riders.add(rider);
	}

	@Override
	public boolean addDriver(IDriver driver) {
		
			return drivers.add(driver);
	}

	@Override
	public IRider searchRiderById(int riderId) {
		return riders.findById(riderId);
	}

	@Override
	public IRider searchRiderByEmail(String email) {
		return riders.findByEmail(email);
	}

	@Override
	public LinkedList<IRider> searchRidersByName(String fullName) {
		return riders.findByName(fullName);
	}

	@Override
	public LinkedList<IRider> searchRidersByHomeCity(String homeCity) {
		return riders.findByHomeCity(homeCity);
	}

	@Override
	public LinkedList<IRider> getAllRiders() {
		return riders.getAll();
	}

	@Override
	public IDriver searchDriverById(int driverId) {
		
		return drivers.findById(driverId);
	}

	@Override
	public IDriver searchDriverByVehiclePlate(String vehiclePlate) {
		
		return drivers.findByVehiclePlate(vehiclePlate);
	}

	@Override
	public LinkedList<IDriver> searchDriversByVehicleType(VehicleType vehicleType) {
		
		return drivers.findByVehicleType(vehicleType);
	}

	@Override
	public LinkedList<IDriver> getAllDrivers() {
		
		return drivers.getAll();
	}

	@Override
	public boolean removeRider(int riderId) {
    IRider removedRider = riders.findById(riderId);
    if (removedRider == null || !riders.removeById(riderId)) {
        return false;
    }

    LinkedList<IRide> allRides = rides.getAllAlphabetically();
    LinkedList<IRide> snapshot = new LinkedList<>();

    if (!allRides.empty()) {
        allRides.findFirst();

        while (true) {
            snapshot.insert(allRides.retrieve());

            if (allRides.last()) {
                break;
            }

            allRides.findNext();
        }
    }

    if (snapshot.empty()) {
        return true;
    }

    snapshot.findFirst();

    while (true) {
        IRide ride = snapshot.retrieve();

        if (ride.hasRider(riderId)) {
            if (ride instanceof IPrivateRide) {
                cleanRideHistories(ride);
                rides.removeRideById(ride.getRideId());
            } else if (ride instanceof ISharedRide) {
                ISharedRide sharedRide = (ISharedRide) ride;
                removeFromHistory(removedRider, ride.getRideId());
                sharedRide.removeParticipantById(riderId);

                if (sharedRide.isEmpty()) {
                    removeFromHistory(ride.getDriver(), ride.getRideId());
                    rides.removeRideById(ride.getRideId());
                }
            }
        }

        if (snapshot.last()) {
            break;
        }

        snapshot.findNext();
    }

    return true;
}

	
	
	private void removeFromHistory(IPerson person, int rideId) {
    LinkedList<IRide> history = person.getRideHistory();

    if (history.empty()) {
        return;
    }

    history.findFirst();

    while (true) {
        if (history.retrieve().getRideId() == rideId) {
            history.remove();
            return;
        }

        if (history.last()) {
            break;
        }

        history.findNext();
    }
}
	

	private void cleanRideHistories(IRide ride) {
    int rideId = ride.getRideId();

    removeFromHistory(ride.getDriver(), rideId);

    if (ride instanceof IPrivateRide) {
        IPrivateRide privateRide = (IPrivateRide) ride;
        removeFromHistory(privateRide.getRider(), rideId);
    } else if (ride instanceof ISharedRide) {
        ISharedRide sharedRide = (ISharedRide) ride;
        LinkedList<IRider> participants = sharedRide.getParticipants();

        if (participants.empty()) {
            return;
        }

        participants.findFirst();

        while (true) {
            removeFromHistory(participants.retrieve(), rideId);

            if (participants.last()) {
                break;
            }

            participants.findNext();
        }
    }
}
	
	
	@Override
	public boolean removeDriver(int driverId) {
    if (drivers.findById(driverId) == null) {
        return false;
    }

    LinkedList<IRide> allRides = rides.getAllAlphabetically();

    if (allRides.empty()) {
        return drivers.removeById(driverId);
    }

    allRides.findFirst();

    while (true) {
        IRide ride = allRides.retrieve();

       if (ride.getDriver().getId() == driverId) {
    		cleanRideHistories(ride);
    		rides.removeRideById(ride.getRideId());

    			if (allRides.empty()) {
       				 break;
   					 }

    		allRides.findFirst();
		}
				else {
					if (allRides.last()) {
						break;
					}
					allRides.findNext();
				}

    }

    return drivers.removeById(driverId);
}

	@Override

	public boolean schedulePrivateRide(String pickupLocation, IDateTime pickupTime, IDateTime dropoffTime,
			String dropoffLocation, int riderId, int driverId) {
		IRider rider = riders.findById(riderId);
		IDriver driver = drivers.findById(driverId);
		if (rider == null ||  driver == null) 
			return false;
		if (pickupTime == null || dropoffTime == null
		        || pickupTime.compareTo(dropoffTime) >= 0) {
		    return false;
		}
		LinkedList<IRide> all = rides.getAllAlphabetically();
		if (!all.empty()) 
		{
			all.findFirst();
			while (true)
			{
				IRide r = all.retrieve();
				boolean driverInvolved = r.getDriver() != null && r.getDriver().getId() == driverId;
				boolean riderInvolved = r.hasRider(riderId);

				if (driverInvolved || riderInvolved)
					if (overlaps(pickupTime, dropoffTime , r.getPickupTime() , r.getDropoffTime()))
						return false;
				if (all.last())
					break;
				all.findNext();
			}
		}
		PrivateRide newRide = new PrivateRide(nextRideId++, pickupLocation, pickupTime, dropoffTime, dropoffLocation, driver);
		newRide.setRider(rider);
		if (!rides.addRide(newRide)) return false;
        driver.getRideHistory().insertFirst(newRide);
        rider.getRideHistory().insertFirst(newRide);
        return true; 
	}



	@Override
	public boolean scheduleSharedRide(String pickupLocation, IDateTime pickupTime, IDateTime dropoffTime,
			String dropoffLocation, int[] riderIds, int driverId) {


		IDriver driver = drivers.findById(driverId);
		if (driver == null)
			return false;

		// Check whether the array is empty or contains some duplicate IDs
		if (riderIds == null || riderIds.length < 2) {
			return false;
		}

		for (int i = 0; i < riderIds.length; i++) {
			if (riders.findById(riderIds[i]) == null) {
				return false;
			}
			for (int j = 0; j < i; j++) {
				if (riderIds[i] == riderIds[j]) {
					return false;
				}
			}
		}



		if (pickupTime == null || dropoffTime == null
		        || pickupTime.compareTo(dropoffTime) >= 0) {
		    return false;
		}

		LinkedList<IRide> all = rides.getAllAlphabetically();
		if (!all.empty()) {
			all.findFirst();
			while (true) {
				IRide r = all.retrieve();

				boolean driverInvolved = r.getDriver() != null && r.getDriver().getId() == driverId;

				boolean riderInvolved = false;
				for (int id : riderIds) {
					if (r.hasRider(id)) {
						riderInvolved = true;
						break; 
					}
				}

				if (driverInvolved || riderInvolved)
					if (overlaps(pickupTime, dropoffTime, r.getPickupTime(), r.getDropoffTime()))
						return false; 

				if (all.last())
					break;
				all.findNext();
			}
		}

		SharedRide newRide = new SharedRide(nextRideId++, pickupLocation, pickupTime, dropoffTime, dropoffLocation, driver);
		for (int id : riderIds)
			newRide.addParticipant(riders.findById(id));

		if (!rides.addRide(newRide)) return false;
        driver.getRideHistory().insertFirst(newRide);
        LinkedList<IRider> participants = newRide.getParticipants();
        participants.findFirst();
        while (true) {
            participants.retrieve().getRideHistory().insertFirst(newRide);
            if (participants.last()) break;
            participants.findNext();
        }
        return true;
	}

	@Override

	public LinkedList<IRide> searchRidesByPickupLocation(String pickupLocation) {
		return rides.findByPickupLocation(pickupLocation);
	}

	@Override

	public LinkedList<IRide> searchRidesByRiderName(String riderName) {
		return rides.findByRiderName(riderName);
	}

	@Override
	public LinkedList<IRider> getSharedRideParticipants(String pickupLocation) {
		LinkedList<IRide> tmp = rides.findByPickupLocation(pickupLocation);
		if (tmp.empty())  return new LinkedList<IRider>(); // we return empty LinkedList
		tmp.findFirst();
		while (true)
		{
			IRide currentRide = tmp.retrieve();
			if (currentRide instanceof ISharedRide )
			{
				ISharedRide s = (ISharedRide) currentRide;
				return s.getParticipants();
			}
			if (tmp.last()) break;
			tmp.findNext();
		}
		return new LinkedList<IRider>(); 
	}

	@Override

	public LinkedList<IRide> getAllRidesAlphabetically() {
		return rides.getAllAlphabetically();
	}
}
