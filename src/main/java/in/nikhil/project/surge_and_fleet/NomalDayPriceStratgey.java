package in.nikhil.project.surge_and_fleet;

import org.springframework.stereotype.Component;

@Component("NORMAL")
public class NomalDayPriceStratgey implements PaymentStrategy {

	public double minuteChage(int num) {
		return 3*num;
	}
	public double hourCharge(int num) {
		return 180*num;
	}
	@Override
	public Double CalculateHourlyPrice(double hour) {
		// 5.02hr or 0.40hr,55hr
		int num1 = (int)hour;
		int num2 = (int) Math.round((hour-num1)*100);
		num1+=num2/60;
		num2+=num2%60;
		return hourCharge(num1)+minuteChage(num2);
	}
	public double  meterDistence(int meter) {
		return 0.1*meter;
	}
	public double  kilometerDistence(int meter) {
		return 10*meter;
	}

	@Override
	public Double CalculateDistanceWisePrice(double distance) {
		int num1 = (int)distance;
		int num2 = (int) Math.round((distance-num1)*100);
		return kilometerDistence(num1)+meterDistence(num2);
	}

}
