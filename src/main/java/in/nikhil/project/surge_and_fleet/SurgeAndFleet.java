package in.nikhil.project.surge_and_fleet;

import java.util.*;

public class SurgeAndFleet {
	public static void main(String[] args) {
		Map<String, PaymentStrategy> strategies = new HashMap<>();
		strategies.put("NORMAL", new NomalDayPriceStratgey());
		strategies.put("SURGE", new SurgePaymentStrategy());
		strategies.put("FESTIVE", new FestiveSeasonPaymentStrategy());
		PriceingStrategyService pricing = new PriceingStrategyService(strategies);

		List<Hexagones> hexes = new ArrayList<>();
		for (Sub_City c : Sub_City.values()) hexes.add(new Hexagones(c, pricing));

		Driver d1 = new Driver(1, "Ramesh", new Vechile(1, "Swift", VechileType.FOUR, "Ramesh", new Location("Andheri")), "111");
		Driver d2 = new Driver(2, "Suresh", new Vechile(2, "Dzire", VechileType.FOUR, "Suresh", new Location("Bandra")), "222");
		hexes.get(0).addDriver(d1);   // ANDHERI
		hexes.get(1).addDriver(d2);   // BANDRA

		RideController rc = new RideController(hexes);
		User u1 = new User(1, "Asha", "Andheri", "999");
		User u2 = new User(2, "Vikram", "Andheri", "888");

		System.out.println(rc.bookARide(u1, 5.20, Sub_City.ANDHERI, "BKC"));
		System.out.println(rc.bookARide(u2, 3.10, Sub_City.ANDHERI, "Dadar")); // borrows Bandra driver at SURGE
		System.out.println(rc.bookARide(u2, 3.10, Sub_City.ANDHERI, "Dadar")); // no drivers left
		
	}
}