

public class Student{
	
	private String Name;
	private int age;
	private double CGPA;
	
	
	public Student()
	{
		System.out.println("This Is Default Constructor"); 
		Name = "Rudro";
		System.out.println(Name);
		age =27;
		System.out.println(age);
		CGPA = 3.98;
		System.out.println(CGPA);		
	}
	

	
	public void setName(String Name)
	{
		this.Name=Name; 
	}
	public String getName()
	{
		return Name; 
	}
	public void setAge(int age)
	{
		this.age = age;
	}
	public int getAge()
	{
		return age;
	}
	public void setCGPA(double CGPA)
	{
		this.CGPA= CGPA;
	}
	public double getCGPA()
	{
	    return CGPA;
	}
	
	
}