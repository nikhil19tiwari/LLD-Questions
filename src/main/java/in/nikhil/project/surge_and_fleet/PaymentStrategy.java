package in.nikhil.project.surge_and_fleet;

public interface PaymentStrategy {
  // here we are going  to design the payment strategy
  public Double CalculateHourlyPrice(double hour);
  public Double CalculateDistanceWisePrice(double distance);
}
