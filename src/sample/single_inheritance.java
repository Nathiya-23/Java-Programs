package java_inheritance;
//class parent{
	//variables
	//methods
//}
//class child{
	//additional variables
	//additional methods
//}
class Animal{
	void eat() {
		System.out.println("animal is eating");
	}
}
class dog extends Animal{
	void bark() {
		System.out.println("dog is barking");
	}
	
}
public class single_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dog d=new dog();
		d.bark();
		d.eat();

	}

}
