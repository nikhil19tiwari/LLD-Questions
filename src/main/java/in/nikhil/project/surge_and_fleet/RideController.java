package in.nikhil.project.surge_and_fleet;

import java.util.*;

public class RideController {
	private final Map<Sub_City, Hexagones> area = new HashMap<>();

	public RideController(List<Hexagones> hexagones) {
		for (Hexagones h : hexagones) area.put(h.getCityName(), h);
	}

	public String bookARide(User u, double value, Sub_City current, String destination) {
		Hexagones home = area.get(current);
		if (home == null) return "Unknown area";
		if (home.checkIsDriverAvalaibale())
			return home.doRide(u, value, WaysOfTravaling.DistanceBased, "NORMAL");

		for (Map.Entry<Sub_City, Hexagones> e : area.entrySet()) {
			if (e.getKey() == current) continue;
			if (e.getValue().checkIsDriverAvalaibale())
				return e.getValue().doRide(u, value, WaysOfTravaling.DistanceBased, "SURGE");
		}
		return "No driver free anywhere";
	}

	public boolean goOnlineDriver(Sub_City a, Driver d)  { return area.get(a).goOnlineDriver(d); }
	public boolean goOfflineDriver(Sub_City a, Driver d) { return area.get(a).goOfflineDriver(d); }
}
