package StudentManagementSystem;

import java.util.Arrays;
import java.util.Scanner;

public class Student {

	
	//instance/class variables for student
	private int age,cpga,registerNumber;
	private String name,dob,dept;
	
	//static variable store the students object array and count
	private static Student [] students;
	private static int count=0;
	
	
	
	private Student()throws Exception{
		
		Scanner scan=new Scanner(System.in);
		
		System.out.println("enter the student full name:");
		this.name=scan.next();
		scan.nextLine();
		
		System.out.println("enter the student age:");
		this.age=scan.nextInt();
		scan.nextLine();
		
		System.out.println("enter the student dob:");
		this.dob=scan.nextLine();
		
		
		System.out.println("enter the student dept:");
		this.dept=scan.nextLine();
		
		
		System.out.println("enter the student registerNumber:");
		this.registerNumber=scan.nextInt();
		
		
		System.out.println("enter the student cgpa:");
		this.cpga=scan.nextInt();
		
		
		students[count]=this;
		count++;
		
	}
	

	
	private static Student createStudent()throws Exception {
		
		return new Student();
		
	}
	
	
	private static void deleteStudent(int registerNumber) {
		boolean val=false;
		for( int i=0;i<Student.students.length;i++){
			
			if(Student.students[i]!=null&&Student.students[i].registerNumber==registerNumber) {
				Student.students[i]=null;
				count--;
				break;
		}
		
	}
		if(!val)System.out.println("student register number doesnt exit!");
	}
	
	
	private static  void getStudent(int registerNumber) {
		boolean val=false;
		for(Student student:students) {
			
			if(student!=null&&student.registerNumber==registerNumber) {
				val=!val;
				System.out.println("registerNumber:"+student.registerNumber+"\n name:"+student.name+"\n age:"+student.age+"\n dept :"+student.dept+"\n cgpa:"+student.cpga+" \n dob:"+student.dob);
break;
				
			}
			
			
			
		}
		
		
		
		if(!val)System.out.println("student register number doesnt exit!");
		
		
	}
	

	
    private static void updateStudent(int registerNumber) {
		boolean val=false;
    	Scanner scan=new Scanner(System.in);
		for( Student student:students){
			
			if(student!=null &&student.registerNumber==registerNumber ) {
				val=!val;
				//name
				System.out.println("old name is:"+student.name+" enter the new name to change or press enter to skip:");
				String newName=scan.nextLine();
				student.name=!newName.isEmpty()?newName:student.name;
				
				//age
				System.out.println("old age is:"+student.age+"enter the new age to change or press 0 to skip:");
				int newAge=scan.nextInt();
				student.age=newAge!=0 && newAge>=18?newAge:student.age;
				
				//cgpa
				System.out.println("old cgpa is:"+student.cpga+" enter the new cgpa to change or press 0 to skip:");
				int cgpa=scan.nextInt();
				scan.nextLine();
				
				student.cpga=cgpa>0?cgpa:student.cpga;
				
				//dob
				System.out.println("old dob is:"+student.dob+" enter the new dob to change or press enter to skip:");
				String dob=scan.nextLine();
				student.dob=!dob.isEmpty()?dob:student.dob;
				
				//dept
				System.out.println("old dept is:"+student.dept+" enter the new dept to change or press enter to skip:");
				String dept=scan.nextLine();
				student.dept=!dept.isEmpty()?dept:student.dept;
				
				
				break;	
//					
		}
			
		}	
		if(!val)System.out.println("student register number doesnt exit!");

	}
    
//    private static getAllStudent() {
//    	
//    	
//    	
//    }
	
	
    
    
    //exposing to public as static only this can be accessed with class name other static are private so one can access it i think
	public static  void init(int size) throws Exception  {
		students=new Student[size];
		int key=0;
		Scanner scan=new Scanner(System.in);
		while(key>=0) {
			System.out.println("press 1 for create a new student \n press 2 for update student \n press 3 for delete student \n press 4 for get  specific student detail \n press 5 for all student details  \n press -1 or any number other than 1to3 to quit ");
		    key=scan.nextInt();
			switch(key) {
			
			
			
			case 1:{ if(count<size)createStudent(); else System.out.println("size is full from this you can only read update delete if create then delete the existing student");
			System.out.println(Arrays.toString(students));
			break;
			}
			case 2:{
				
				 scan=new Scanner(System.in);
				 System.out.println("are you sure about entering update mode or just checking yesto update or no just checking ");
				 
				 String prompt=scan.nextLine().trim();
				 if(prompt.equals("yes")){
					 System.out.print("enter the student registerNumber to edit :");
					 String registerNumber=scan.nextLine();
					 updateStudent(Integer.parseInt(registerNumber));
					 System.out.println(Arrays.toString(students));
				 }
					 
				break;
				
			
			}
			case 3:{
				 scan=new Scanner(System.in);
				 System.out.println("this delete mode are sure u wanna enter in this mode yes or no just checking:");
				 String prompt=scan.nextLine().trim();
				 if(prompt.equals("yes")) {
					 
					 System.out.print("enter the student registerNumber to delete cant be undone :");
					 String registerNumber=scan.nextLine();
					 deleteStudent(Integer.parseInt(registerNumber));
					 System.out.println(Arrays.toString(students));
					 
					 
				 }
				 
				break;
				
			}
			
			case 4:{
				scan=new Scanner(System.in);
				 System.out.print("enter the student registerNumber to search there details: :");
				 String registerNumber=scan.nextLine();
				 getStudent(Integer.parseInt(registerNumber));
				 break;
				
				 
				 
				
			}
			
			case 5:{
				
				for(Student s:students) {
					if(s!=null)System.out.println("name:"+s.name+"\n age:"+s.age+"\n cgpa:"+s.cpga+"\n dob:"+s.dob+" \n dept:"+s.dept+"\n registerNumber:"+s.registerNumber);
				}
				break;
			}
			
			default:{
				key=-1;
				break;
				
			}
			

	}
		
	
	}
		System.out.println("you quitted the program!");
	}
	
	

}
