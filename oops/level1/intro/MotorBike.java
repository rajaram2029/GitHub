package oops.level1.intro;

public class MotorBike {

	private int speed;
	/*public int getSpeed() {
		return speed;
	}
	public void setSpeed(int speed) {
		this.speed = speed;
	}*/
		void start() {
		System.out.println("Bike Started");
		
	}
		@Override
		public String toString() {
			return "MotorBike speed=" + speed;
		}
		
}
