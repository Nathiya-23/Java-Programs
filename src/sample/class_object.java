package methods_parameters;


public class class_object {
	static class Student{
	    String name;
	    int rollno;
	    int marks;
	    void display() {
	    	System.out.println(name);
	        System.out.println(rollno);
	        System.out.println(marks);
	    	
	    }
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student();
        s1.name = "Nadiya";
        s1.rollno = 101;
        s1.marks = 90;

        Student s2 = new Student();
        s2.name = "Priya";
        s2.rollno = 102;
        s2.marks = 85;

        s1.display();
        s2.display();
        
	}

}
