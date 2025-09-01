package sample;

class Student{

	String name;//property of class

	int age;

	String Studentclass;

	public Student(String studentName,int studentage) {

		this.name = studentName;

		this.age = studentage;

		//this.class =

	}

	public Student() {

		this.age = 18;

		this.name = "Default name";

		System.out.print("Default constructor");

	}

	public void display() {

		System.out.println("age: "+age+"\nname: "+name);//output

	}

}

public class Parameterconstrctor {


	public static void main(String[] args) {

		Student std = new Student();

		Student std1 = new Student("slesha",18);//assigning the values

		std1.display();//calling the method

		std.display();

	}


}
