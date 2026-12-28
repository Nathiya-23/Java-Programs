package methods_parameters;

public class methods {
	static class Car{
		String color;
		int speed;
		void accelerate() {
			speed=speed+20;
			System.out.print("Speed:"+speed);
		}
		void brake() {
			speed=speed-10;
			System.out.println("speed:"+speed);
			
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c=new Car();
		c.color="red";
		c.speed=40;
		System.out.println("color:"+c.color);
		c.accelerate();
		c.brake();
		
		

	}

}
