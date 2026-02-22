// static variables

class Employee{
	
	int id; 
	String name;
	int age;
	String branch;
	static String joiningDate="16Feb26";

	void working(){ 
		System.out.println("Doing work...");
	}
}
class Duckcreek{
	public static void main(String args[]){
		System.out.println(Employee.joiningDate);
		Employee e1 = new Employee();
		System.out.println(e1.joiningDate);
		Employee e2 = new Employee();
		System.out.println(e2.joiningDate);
		

	}
}

class SaintGobain{
	public static void main(String args[]){
		System.out.println(Employee.joiningDate);
		Employee e1 = new Employee();
		System.out.println(e1.joiningDate);
		Employee e2 = new Employee();
		System.out.println(e2.joiningDate);
		

	}
}

class Capgemini{
	public static void main(String args[]){
		System.out.println(Employee.joiningDate);
		Employee e1 = new Employee();
		System.out.println(e1.joiningDate);
		Employee e2 = new Employee();
		System.out.println(e2.joiningDate);
		

	}
}



