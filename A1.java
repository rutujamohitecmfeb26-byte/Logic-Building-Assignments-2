//wajp to read marks between 0 to 100 and print grade
// m : 80-->A , 60-->B , 40-->C , else D

class Marks{
public static void main(String args[])
{
	int math=80;
	int science=85;
	int history=90;
	double avg = (math + science + history)/3.0;

	System.out.println("Math: "+math);
	System.out.println("Science: "+science);
	System.out.println("History: "+history);
	System.out.println("Average: "+avg);
	
	if(m < 0)
		System.out.println("Invalid marks");
	else if(m > 100)
		System.out.println("Invalid marks");
	else if(m >= 90)
		System.out.println("Grade: A");
	else if(m >= 70)
		System.out.println("Grade: B");
	else if(m >= 50)
		System.out.println("Grade: C");
	else if(m >= 30)
		System.out.println("Grade: D");
	else 
		System.out.println("Result: Fail");
}
}



