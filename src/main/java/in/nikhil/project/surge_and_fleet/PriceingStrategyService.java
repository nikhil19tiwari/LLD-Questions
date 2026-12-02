package in.nikhil.project.surge_and_fleet;

import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class PriceingStrategyService {

	public Map<String,PaymentStrategy> map;
	public PriceingStrategyService(Map<String,PaymentStrategy> map) {
		this.map = map;
	}
	public double getFinalPrice(String type,WaysOfTravaling ways,Double timeOrHour) {
		if(type == null || ways == null) {
			throw new IllegalArgumentException("Type or ways is null kindly check that !");
		}
		PaymentStrategy strategy = map.get(type.toUpperCase());
		if (strategy == null) {
		    throw new IllegalArgumentException("No pricing strategy for: " + type);
		}
		return switch(ways) {
		case TimeBased-> strategy.CalculateHourlyPrice(timeOrHour);
		case DistanceBased-> strategy.CalculateDistanceWisePrice(timeOrHour);
		};
	}
	
}
