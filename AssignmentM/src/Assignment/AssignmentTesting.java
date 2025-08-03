package Assignment;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class AssignmentTesting {
	private ArrayList<Integer> list = new ArrayList<>();
	 public int randomStudentId() {
	        // create an ArrayList to store random numbers


	        // create a Random object to generate random numbers
	        Random rand = new Random();
	        int num = rand.nextInt(100); // generates a random number between 0 and 99
	        for (int i = 0 ; i < list.size();i++) {
	        	if (list.get(i)==num) {
	        		int num1 = rand.nextInt(100);
	        		num = num1;
	        	}
	        }
	        // generate 10 random numbers and add them to the ArrayList
	        list.add(num);
	        // print the ArrayList
	        return num;
	    }
	public static void main(String[] args) throws Exception {

		//create college object
				College college = new College();
				AssignmentTesting testing = new AssignmentTesting();
			    Scanner myObj = new Scanner(System.in);  // Create a Scanner object
			    
			    System.out.println("------------------------------------X-----------------------------------------------");
			    System.out.println("Welcome to Mahid's Assignment Testing Part,"
			    		+ " to proceed please read the below requirements and follo the procedures as needed.");
			    
			    System.out.println("User Requirements A");
			    System.out.println("1- Student records:");
			    System.out.println("*********** Enter 1 to create new Student                *************");
			    System.out.println("*********** Enter 2 to print all Students                 *************");
			    System.out.println("*********** Enter 3 to get a student details              *************");
			    System.out.println("User Requirements B");
			    System.out.println("3- Student records:");
			    System.out.println("*********** Enter 4 to return a student object            *************");
			    System.out.println("*********** Enter 5 to get students have surname with a particular search string  *************");
			    System.out.println("*********** Enter 6 to Remove a student                   *************");
			    System.out.println("User Requirements A");
			    System.out.println("2- Course records:");
			    System.out.println("*********** Enter 7 to create new Courses                 *************");
			    System.out.println("*********** Enter 8 to print all Courses                  *************");
			    System.out.println("*********** Enter 9 to get a single Course Details        *************");
			    System.out.println("User Requirements B");
			    System.out.println("4- Course records:");
			    System.out.println("*********** Enter 10 to return a Course Object             *************");
			    System.out.println("*********** Enter 11 to get course by title contains a particular search string   *************");
			    System.out.println("*********** Enter 12 to remove a course from courses via Id *************");
			    System.out.println("User Requirements C");
			    System.out.println("5- Enrolment records:");
			    System.out.println("*********** Enter 13 to create Enrolments *************");
			    System.out.println("*********** Enter 14 to get students unenroled(removed) from a Course *************");
			    System.out.println("*********** Enter 15 to get studentEnroledInCourses       *************");
			    System.out.println("*********** Enter 16 to get getStudentsForCourse         *************");
			    System.out.println("User Requirements D");
			    System.out.println("6- Enrolment records:");
			    System.out.println("*********** Enter 17 to get enrolmentsbetweenDates       *************");
			    System.out.println("*********** Enter 18 to exit                             *************");
			    
			    System.out.println("-----------------------------------------------------------------------------------");
			    // students objects 
				Student newStudent1 =  new Student(testing.randomStudentId(),"Raja", "Maddi", "01201234460");
				Student newStudent2 =  new Student(testing.randomStudentId(),"Chaudary", "Ahmed", "01811234561");
				Student newStudent3 =  new Student(testing.randomStudentId(),"Hassan", "Butt", "01221534661");
				Student newStudent4 =  new Student(testing.randomStudentId(),"Ali", "Agha", "01242534672");
			  	// create  courses objects 
				Course newCourse1 =  new Course(testing.randomStudentId(),"Administration and  Finance", 9500);
				Course newCourse2 =  new Course(testing.randomStudentId(),"Computer Science Fundamentals", 9500);
				Course newCourse3 =  new Course(testing.randomStudentId(),"Computing Infrastructure", 9500); 
			    for(;;)
			    {
				    System.out.println(" Please Enter an Option! ");
				    String option = myObj.nextLine();  // Read user input
				    
				    switch(option) {
				    case "1":
				    	// create students objects
					
						
						// add students
						college.addStudent(newStudent1);
						college.addStudent(newStudent2);
						college.addStudent(newStudent3);
						college.addStudent(newStudent4);
				    	System.out.println("************* The Following Students are Created Successfully *****************");
				    	college.getStudentsList();
				    	break;
				    case "2":
				    	college.getStudentsList();
				      break;
				    case "3":
				    	// get a single Student Details
				    	college.getStudentsList();
				    	System.out.println("Enter a Student Id From above");
				    	int std_id = Integer.parseInt(myObj.nextLine());  // Read user input
				    	college.getStudentDetails(std_id);
						break;
				    case "4":
				    	// return a student object with a particular student ID number
				    	college.getStudentsList();
				    	System.out.println("Enter a Student Id From above");
				    	int s_id = Integer.parseInt(myObj.nextLine());  // Read user input
				    	//university.getStudent(s_id);
				    	college.findStudent(s_id);
						break;
				    case "5":
				    	//search for and print all students where their surname contains a particular search string
				    	college.getStudentsList();
				    	System.out.println("Enter surname contains a particular search string From above");
				    	String surname = myObj.nextLine();  // Read user input
				    	college.getStudentBySurname(surname);
						break;
				    case "6":
				    	// Remove a student with a particular Id
				    	college.getStudentsList();
				    	System.out.println("Enter Student Id from the above to remove a student");
				    	int st_id = Integer.parseInt(myObj.nextLine());  // Read user input
				    	college.removeStudent(st_id);
					  	System.out.println("After Removing a student from the list");
					  	college.getStudentsList();
						break;
				    case "7":
				  
						
						// a. add a new course
				    	college.addCourse(newCourse1);
				    	college.addCourse(newCourse2);
				    	college.addCourse(newCourse3);
						
					  	System.out.println("***** All the Courses that are created *********");
					  	college.getCoursesList();
						break;
				    case "8":
				    	college.getCoursesList();
				    	break;
				    case "9":
				    	college.getCoursesList();
						// b. for a given course ID number print the course object
						System.out.println("Enter Course Id from the above Courses");
				    	int crs_id = Integer.parseInt(myObj.nextLine());  // Read user input
				    	college.findCourse(crs_id);
						break;
				    case "10":
				    	college.getCoursesList();
						// b. for a given course ID number print the course object
						System.out.println("Enter Course Id from the above Courses");
				    	int course_id = Integer.parseInt(myObj.nextLine());  // Read user input
				    	college.findCourse(course_id);
				    	
						break;
						
				    case "11":
				    	// search for and print all courses whose title contains a particular search string
				    	college.getCoursesList();
				    	System.out.println("Enter Title contains a particular search string From above");
				    	String title = myObj.nextLine();  // Read user input
				    	college.getCourseByTitle(title);
						break;
				    case "12":
				    	// Remove a Course with a particular Id
				    	college.getCoursesList();
				    	System.out.println("Enter course Id from the above to remove a course");
				    	int c_id = Integer.parseInt(myObj.nextLine());  // Read user input
				    	college.removeCourse(c_id);
					  	System.out.println("After Removing a Course from the list");
					  	college.getCoursesList();
					  	
						break;
				    case "13":
						System.out.println("--------------  Enrolments -------------");
						//university.addEnrolment(s_id, c_id );
						Scanner s11 = new Scanner(System.in);
				    	System.out.println("Please put your Student ID number: ");
				    	int s12 = s11.nextInt();
				    	System.out.println("Please put your Course ID number: ");
				    	int s13 = s11.nextInt();
				    	Enrolment test5 = new Enrolment(s12, s13, LocalDate.now());
				    	college.addEnrolment(test5);
						
						
						//university.enrolStudentInCourse(test5, newCourse3, LocalDate.now());
						//university.enrolStudentInCourse(test5, newCourse1, LocalDate.now());
						
						System.out.println("--------------  Enrolments are created go ahead -------------");
						break;
				    case "14":
				    	// Un- Enrol a student from a course
				    	Scanner s6 = new Scanner(System.in);
				    	System.out.println("Please put your first name: ");
				    	String s7 = s6.next();
				    	System.out.println("Please put your last name: ");
				    	String s8 = s6.next();
				    	System.out.println("Please put your phone number: ");
				    	String s9 = s6.next();
				    	System.out.println("Please put your ID number: ");
				    	int s10 = s6.nextInt();
				    	Student test3 = new Student(s10, s7, s8, s9);
				    	Scanner c5 = new Scanner(System.in);
				    	System.out.println("Please put the course ID number: ");
				    	int c6 = c5.nextInt();
				    	System.out.println("Please put the course title: ");
				    	String c7 = c5.next();
				    	Scanner b1 = new Scanner (System.in);
				    	System.out.println("Please put the course fee: ");
				    	float b2 = b1.nextFloat();
				    	
				    	Course test4 = new Course(c6, c7, b2);
				    	
				    	college.unenrolStudentFromCourse(test3, test4);
						break;
				    case "15":
				    	// studentEnroledInCourses 
				    	Scanner s1 = new Scanner(System.in);
				    	System.out.println("Please put your first name: ");
				    	String s2 = s1.next();
				    	System.out.println("Please put your last name: ");
				    	String s3 = s1.next();
				    	System.out.println("Please put your phone number: ");
				    	String s4 = s1.next();
				    	System.out.println("Please put your student ID number: ");
				    	int s5 = s1.nextInt();
				    	Student test = new Student(s5, s2, s3, s4);
				    	college.studentEnroledInCourses(test);
						break;
				    case "16":
				    	Scanner c1 = new Scanner(System.in);
				    	System.out.println("Please put the course ID number: ");
				    	int c2 = c1.nextInt();
				    	System.out.println("Please put the course title: ");
				    	String c3 = c1.next();
				    	
				    	
				    	Course test1 = new Course(c2, c3, 9500);
				    	college.getStudentsForCourse(test1);
						break;
				    case "17":
				    	Scanner a1 = new Scanner(System.in);
				    	System.out.println("Please insert the year: ");
				    	int year = a1.nextInt();
				    	System.out.println("Please insert the month: ");
				    	int month = a1.nextInt();
				    	System.out.println("Please insert the day: ");
				    	int day = a1.nextInt();
				    	college.enrolmentsbetweenDates(LocalDate.of(year,month,day));
				    	
//				    	String sDate = "16-06-2021";
//						String eDate = "31-12-2022";
//						university.enrolmentsbetweenDates(sDate,eDate);
						break;
				    case "18":
				    	System.out.println("Thanks for having a look. GoodBye!!");
				    	break;
				    default:
				    	break;   
					  	}

		    }
				
	}

			    }
