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

class Application{
	ArrayList<Student>students=new ArrayList<>();
	double sum=0;
	
	public void addStudent(Student stu){
		students.add(stu);
	}
	public void displayStudents(){
		for(Student s:students){
			s.display();
		}
	}
	public void search(String id){
		int display=0;
		for(Student s:students){
			if(s.getStudentId().equals(id)){
				s.display();
				break;
			}else{
				display++;
				if(display==(students.size())){
					System.out.println("no one! please input correct student id");
				}
			}
		}
	}
	public void avarege(){
		
		for(Student s:students){
			sum=sum+s.getMarks();
		}
		System.out.println("avarege : "+sum/students.size());
	}
	
}