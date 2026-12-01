package in.nikhil.project.surge_and_fleet;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.stereotype.Component;

@Component 
public class Hexagones {
	public static record userResponse(String phone,Driver driver,Double totalFair,LocalTime toRecive) {}
	private Sub_City subCityName;
	private static final List<Driver> avaliableDriverList =Collections.synchronizedList(new ArrayList<>());
	private static final Map<String,Driver> busyDriverList = new ConcurrentHashMap<>();
	PriceingStrategyService paymentPriceingStrategyService;
	public Hexagones(Sub_City subCityName,PriceingStrategyService paymentPriceingStrategyService) {
		this.subCityName = subCityName;
		this.paymentPriceingStrategyService=paymentPriceingStrategyService;	
	}
	public void addDriver(Driver driver) {
		avaliableDriverList.add(driver);
	}
	public String doRide(User user,Double timeOrHour,WaysOfTravaling waytoRide,String type) {
		ExecutorService executor = Executors.newFixedThreadPool(5);
		boolean checkDriverAvalibility = checkIsDriverAvalaibale();
		// step 1-> check for driver avalibility
		if(!checkDriverAvalibility)return DriverAvalibility.DriverNOtAvaliable.toString();
		//check the total price 
		double price = paymentPriceingStrategyService.getFinalPrice(type, waytoRide, timeOrHour);
	    Driver d = avaliableDriverList.get(0);
	    avaliableDriverList.remove(0);
	    busyDriverList.put(d.getPhone(), d);
	    CompletableFuture<Void> data = CompletableFuture.supplyAsync(()->{
	    	System.out.println("Hello "+user.getUsername()+" welcome to Ride our  driver "+d.getName()+" will safely let your destination");
	       return "Pick Up Location reached";
	    },executor).thenApply( s->{
	    	System.out.println(s);
	    	return "Destination Reached";
	    }).thenAccept(s->{
	    	System.out.println("finalyy you reached :"+s );
	    });
		return "Ride Successfully Happned";
	}
	public boolean checkIsDriverAvalaibale() {
		return avaliableDriverList.isEmpty();
	}
}
