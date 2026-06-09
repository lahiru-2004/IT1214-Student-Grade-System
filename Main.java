import java.util.*;

class  Student{
	private String studentId;
	private String name;
	private int marks;
	
	Student(String studentId,String name,int marks){
		this.studentId=studentId;
		this.name=name;
		this.marks=marks;
	}
	
	
	public String getStudentId(){
		return studentId;
	}
	public String getName(){
		return name;
	}
	public int getMarks(){
		return marks;
	}
	public void display(){
		System.out.println("student ID : "+studentId+" | student name : "+name+" | marks : "+marks);
	}
}