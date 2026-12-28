package methods_parameters;
class Student{
	int id;
	String name;
	Student(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
	}
}

public class parameter_passing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student(101,"anu");
		Student s2=new Student(102,"arun");
		s1.display();
		s2.display();
		

	}

}
