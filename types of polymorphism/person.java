class  Person{
	static void drive(Bike b){
		System.out.println("Person Bike-param");
	}
	void drive(Car b){
		System.out.println("Person Car-param");
	}
	void eat(){
		System.out.println("Person eat");
	}
	void sleep(){
		System.out.println("Person sleep");
	}
}

class Student extends Person {
	static void drive(Bike b){
		System.out.println("Student Bike-param");
	}
	void drive(Bus b){
		System.out.println("Student Bus-param");
	}
	void eat(){
		System.out.println("Student eat");
	}
} 

class Test15_TypesOfPoly {
	public static void main(String[] args) {
		Person p1 = new Student();
		p1.drive(new Bike());
		p1.drive(new Car());
		//p1.drive(new Bus());
		p1.eat();  
		p1.sleep();
	}
}

class Vehicle{ };
class Bus extends Vehicle{   };
class Car extends Vehicle{  };
class Bike extends Vehicle{  };