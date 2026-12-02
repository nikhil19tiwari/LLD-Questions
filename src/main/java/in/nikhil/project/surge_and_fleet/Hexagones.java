

package in.nikhil.project.surge_and_fleet;

import java.util.*;
import java.util.concurrent.*;

public class Hexagones {
	private final Sub_City subCityName;
	private final List<Driver> availableDrivers = new ArrayList<>();
	private final Map<String, Driver> busyDrivers = new HashMap<>();
	private final Map<String, Driver> offlineDrivers = new HashMap<>();
	private final PriceingStrategyService pricing;
	private static final ExecutorService executor = Executors.newFixedThreadPool(5);

	public Hexagones(Sub_City subCityName, PriceingStrategyService pricing) {
		this.subCityName = subCityName;
		this.pricing = pricing;
	}
	public static void shutdown() { executor.shutdown(); }

	public synchronized void addDriver(Driver d) { availableDrivers.add(d); }
	public Sub_City getCityName() { return subCityName; }

	public synchronized boolean checkIsDriverAvalaibale() {
		return !availableDrivers.isEmpty();               // was inverted
	}

	public String doRide(User user, Double value, WaysOfTravaling way, String type) {
		double price = pricing.getFinalPrice(type, way, value); // compute BEFORE taking a driver
		Driver d;
		synchronized (this) {                                   // check + take must be atomic
			if (availableDrivers.isEmpty()) return DriverAvalibility.DriverNOtAvaliable.toString();
			d = availableDrivers.remove(0);
			busyDrivers.put(d.getPhone(), d);
		}
		CompletableFuture.supplyAsync(() -> {
			System.out.println("Hello " + user.getUsername() + ", driver " + d.getName() + " is on the way");
			return "Pick Up Location reached";
		}, executor).thenApply(s -> {
			System.out.println(s);
			return "Destination Reached";
		}).thenAccept(s -> {
			System.out.println("Finally: " + s);
			synchronized (Hexagones.this) {                     // driver was never released before
				busyDrivers.remove(d.getPhone());
				availableDrivers.add(d);
			}
		});
		return "Ride booked in " + subCityName + ", fare = " + price;
	}

	public synchronized boolean goOfflineDriver(Driver driver) {
		if (driver == null) throw new IllegalArgumentException("Driver is null");
		boolean removed = availableDrivers.removeIf(x -> x.getPhone().equals(driver.getPhone()));
		if (removed) offlineDrivers.put(driver.getPhone(), driver);
		return removed;
	}

	public synchronized boolean goOnlineDriver(Driver driver) {
		if (driver == null) throw new IllegalArgumentException("Driver is null");
		Driver d = offlineDrivers.remove(driver.getPhone());
		if (d == null) { System.out.println("Driver is not offline"); return false; }
		availableDrivers.add(d);
		return true;
	}
}
