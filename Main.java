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
class main{
	
	static void print(String msg){
		System.out.println(msg);
	}
	public static void main(String arg[]){
	Scanner sc1=new Scanner(System.in);
	Scanner sc2=new Scanner(System.in);
	Application a1=new Application();
	Student s1;

	int choice;
	print("\nstudent managemante system\n");
	do{
	print("\n----MENU---------------\n");
	print("1 : add students to database");
	print("2 : see list all students");
	print("3 : search students");
	print("4 : calculate avarege marks ");
	print("5 : exit ");
	print("-----------------------\n");
	System.out.print("enter nuber from menu : ");
	
	choice =sc1.nextInt();//we can update( choice filer)
	switch(choice){
		case 1:
			print("\n* add student\n");
			System.out.print("enter student Id : ");//we can update( privent same Id entering)
			String id=sc2.nextLine();
			System.out.print("enter student name : ");
			String n=sc2.nextLine();
			System.out.print("enter marks : ");
			int m=sc1.nextInt();
			s1=new Student(id,n,m);
			a1.addStudent(s1);
			print("succesfully added ");
			break;
		case 2:
			print("\n* list of students\n");
			a1.displayStudents();
			break;
		case 3:
			print("\n* search\n");
			System.out.print("enter student id : ");
			a1.search(sc2.nextLine());
			break;
		case 4:
			print("\n* avarage marks\n");
			a1.avarege();
			break;
		case 5:
			print("* exiting...");
			break;
		default:
			break;
	}
	}while(choice!=5);
	}
}