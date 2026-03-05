package StudentManagementSystem;

import java.util.Arrays;
import java.util.Scanner;

public class StudentManagementSystem  {

	
	
     
	public static void main(String[] args) {
		  
		System.out.println("welcome to student management system enter the number of students in the batch:");
		Scanner scan=new Scanner(System.in);
		
		try {
			
			Student.init(scan.nextInt());
		}
		catch(Exception e) {
			System.out.println(e);
			System.out.println("this Exception caused because you have entered wrong number other than specified number or entered int instead of String vice versa");
			
		}
		
		
        
          
		}
		

	}


//arthmetic exception
//filenotFroundException

