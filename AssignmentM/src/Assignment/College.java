package Assignment;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;





public class College {
	 private ArrayList<Student> students;
	 private ArrayList<Course> courses;
	 private ArrayList<Enrolment> enrolments;
	 
	 
	 public College() {
	     students = new ArrayList<Student>();
	     courses = new ArrayList<Course>();
	     enrolments = new ArrayList<Enrolment>();
	 }
	 

	 // a) add a new student
	 public void addStudent(Student student) {
	     students.add(student);
	 }
	 
	 // b) for a given student ID number print the student’s details
	 public void getStudentDetails(int id)
	 {
	 	boolean flage = false;
	 	for(Student student : students)
	 	{
	 		if(student.getId() == id)
	 			{
	 			flage = false;
	 			System.out.println("Student Details");
	 			System.out.println("Id: "+student.getId());
	 			System.out.println("First Name : "+student.getfirstName());
	 			System.out.println("Last Name : "+student.getlastName());
	 			System.out.println("Phone Number : "+student.getPhoneNumber());
	 			break;
	 			}
	 		else
	 		{
	 			flage = true;
	 			
	 		}
	 	}
	 	if(flage)
	 	{
	 		System.out.println("Student with "+ id + " doesn't exist!");	
	 	}
	 }
	 
	 // c)  print a list all students
	 public void getStudentsList()
	 {
	 	System.out.println("Student:");
	 	for(Student student : students)
	 	{
	 		System.out.println(student.getId()+","+ student.getfirstName()+","+ student.getlastName()+","+ student.getPhoneNumber());
	 	}
	 }
	 
	 // d)  return a student object with a particular student ID number
//	 public void getStudent(int id)
//
//	 {
//	 	boolean flage = false;
//	 	for(Student student : students)
//	 	{
//	 		if(student.getId() == id)
//	 			{
//	 			flage = false;
//	 			System.out.println("Student Object: ");
//	 			System.out.println(student.getId()+","+ student.getfirstName()+","+ student.getlastName()+","+ student.getPhoneNumber());
//	 			break;
//	 			}
//	 		else
//	 		{
//	 			flage = true;
//	 			
//	 		}
//	 	}
//	 	if(flage)
//	 	{
//	 		System.out.println("Student with "+ id + " doesn't exist!");	
//	 	}
//	 }

	 // e)  search for and print all students where their surname contains a particular search string
	 public void getStudentBySurname(String sname)
	 {
	 	   boolean flage = false;
	 	 System.out.println("The Following objects Contains "+ sname +" in their surname");
	 		for(Student student : students)
	 		{
	 			if(student.getlastName().contains(sname))
	 				{
	 				flage = false;
	 				
	 				System.out.println(student.getId()+","+ student.getfirstName()+","+ student.getlastName()+","+student.getPhoneNumber());
	 				}
	 			else
	 			{
	 				flage = true;
	 				
	 			}
	 		}
	 }
	 
	 // f)  remove a student with a particular student ID number
	 public void removeStudent(int id) {
	 	boolean flage = false;
	 	for(Student student: students)
	 	{
	 		if(student.getId() == id)
	 		{
	 			flage = false;
	 			students.remove(student);
	 			break;
	 		}
	 		else
	 		{
	 			flage = true;
	 		}
	 	}
	 	if(flage)
	 	{
	 		System.out.println("Student with Id "+ id + "doesn't exist!");
	 	}

	 	for (Student student: students)
	 	{
	 		System.out.println(student.getId()+","+ student.getfirstName()+","+ student.getlastName()+","+student.getPhoneNumber());
	 	}
	     
	 }

	 
	 // add a new course

	 public void addCourse(Course course) {
	     courses.add(course);
	 }

	 // print all courses
	 // b. for a given course ID number print the course details
	 public void getCourseDetail(int id)
	 {
	 	boolean flage = false;
	 	for(Course course : courses)
	 	{
	 		if(course.getId() == id)
	 			{
	 			flage = false;
	 			System.out.println("Student Details");
	 			System.out.println("Id: "+course.getId());
	 			System.out.println("Title : "+course.getTitle());
	 			System.out.println("EnrolmentFee : "+course.getEnrolmentFee());
	 			break;
	 			}
	 		else
	 		{
	 			flage = true;
	 			
	 		}
	 	}
	 	if(flage)
	 	{
	 		System.out.println("Course with "+ id + " doesn't exist!");	
	 	}
	 } 
	 // c. print a list of all courses
	 public void getCoursesList()
	 {
	 	System.out.println("Courses:");
	 	for(Course course : courses)
	 	{
	 		System.out.println(course.getId()+","+ course.getTitle()+","+ course.getEnrolmentFee());
	 	}
	 }
	 //get a single Course
	 // d. return a course object with a particular course ID number
//	 public void getcourse(int id)
//	 {
//	 	boolean flage = false;
//	 	for(Course course : courses)
//	 	{
//	 		if(course.getId() == id)
//	 			{
//	 			flage = false;
//	 			System.out.println("Course Object: ");
//	 			System.out.println(course.getId()+","+ course.getTitle()+","+ course.getEnrolmentFee());
//	 			break;
//	 			}
//	 		else
//	 		{
//	 			flage = true;
//	 			
//	 		}
//	 	}
//	 	if(flage)
//	 	{
//	 		System.out.println("Course with "+ id + " is not exist!");	
//	 	}
//	 }
	 // e.search for and print all courses whose title contains a particular search string
	 public void getCourseByTitle(String Title)
	 {
	 	   boolean flage = false;
	 	 System.out.println("The Following objects Contains "+ Title +" in their Title");
	 		for(Course course : courses)
	 		{
	 			if(course.getTitle().contains(Title))
	 				{
	 				flage = false;
	 				
	 				System.out.println(course.getId()+","+ course.getTitle()+","+ course.getEnrolmentFee());
	 				}
	 			else
	 			{
	 				flage = true;
	 				
	 			}
	 		}
	 		
	 		{
	 			
	 		}
	 }
	 // f. remove a course with a particular course ID number
	 public void removeCourse(int id) {
	 	boolean flage = false;
	 	for(Course course: courses)
	 	{
	 		if(course.getId() == id)
	 		{
	 			flage = false;
	 			courses.remove(course);
	 			break;
	 		}
	 		else
	 		{
	 			flage = true;
	 		}
	 	}
	 	if(flage)
	 	{
	 		System.out.println("Course with Id "+ id + " does not exist!");
	 	}

	 	for (Course course: courses)
	 	{
	 		System.out.println(course.getId()+","+ course.getTitle()+","+ course.getEnrolmentFee());
	 	}
	     
	 } 	
	 // Enrol a student in course
//	 public void enrolStudentInCourse(Student student, Course course, String date) throws ParseException {
//	 	SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy"); 
//	 	Date enrolmentDate = formatter.parse(date);
//	     Enrolment enrolment = new Enrolment(student.getId(), course.getId(),enrolmentDate);
//	     enrolments.add(enrolment);
//	 }
	// d)  return a student object with a particular student ID number
	 public Student findStudent(int Id) 
	    {   
		 	Student test1 = null;
	        for (Student student : students) {
	          if (student.getId() == (Id)) {
	        	  System.out.println(student.getId()+","+ student.getfirstName()+","+ student.getlastName()+","+student.getPhoneNumber());
	        	  test1 = student;
	        	  //return student;
	          }
	        }
	        
	        return test1 ;
	      }
	// d. return a course object with a particular course ID number
	 public Course findCourse(int Id) {
		 Course test2 = null;
		 for (Course course : courses) {
			 if (course.getId()== (Id)) {
				 System.out.println(course.getId()+","+ course.getTitle()+","+ course.getEnrolmentFee());
				 test2 = course;
				 //return course;
			 }
		 }
		 return test2;
	 }
	// Enrol a student in course
	 public void addEnrolment(Enrolment e1) {
		 enrolments.add(e1);
		 for (Enrolment test : enrolments) {
			 test.printDetails();
		 }
		 
	 }
	     //   Student student = findStudent(studentId);
	       // Course course = findCourse(courseId);
	       // LocalDate test1 = test;

////	        if (student == null || course == null) {
////	            System.out.println("Error: Invalid student or course ID.");
////	            return;
////	        }
////
////	        Enrolment enrolment = new Enrolment(student, course, test);
////	        enrolments.add(enrolment);
////
////	        System.out.println("Enrolment added: " + enrolment.toString());
//	    }
	 // Enrol a student in course
//	 public void enrolStudentInCourse(Student student, Course course, LocalDate date) throws ParseException {
//		// SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
//		 // Date enrolmentDate = formatter.parse(date);
//		 Enrolment enrolment = new Enrolment(student.getId(),course.getId(),date);
//		 for (int i=0 ; i<=enrolments.size();i++) {
//			 
//		 }
//		 enrolments.add(enrolment);
//		 for (Enrolment enrolment1 : enrolments ) {
//			 enrolment1.printDetails();
//			 
//		 }
//		 
//	 }
	 

	 // unenrolStudentFromCourse
	 public void unenrolStudentFromCourse(Student student, Course course) throws ParseException {
	     Enrolment enrolmentToRemove = null;
	     for (Enrolment enrolment : enrolments) {
	         if (enrolment.getStudentId() == student.getId() && enrolment.getCourseId() == course.getId()) {
	             enrolmentToRemove = enrolment;
	             break;
	         }
	     }
	     if (enrolmentToRemove != null) {
	         enrolments.remove(enrolmentToRemove);
	     }
	     //System.out.println(enrolments.size());
	    System.out.println("__________________________ Remaining Enrolments ______________________________");
	     for(Enrolment enrol : enrolments)
			{
	     	//String studentName = students.get(studentId).getfirstName();
//	     	Format formatter = new SimpleDateFormat("dd/MM/yyyy");
//	     	String s = formatter.format(enrol.getEnrolmentDate());
	     	System.out.println(enrol.getStudentId() + ", " + enrol.getCourseId() + ", " + enrol.getEnrolmentDate()); 

			}
	    
	 }
	 // return students enroled in each course
	 public void studentEnroledInCourses(Student student) {
		 //System.out.println(student.getId());
	     List<Course> coursesForStudent = new ArrayList<>();
	     for (Enrolment enrolment : enrolments) {
	         if (enrolment.getStudentId() == student.getId()) {
	             for (Course course : courses) {
	            	 //System.out.println(course.getId());
	                 if (course.getId() == enrolment.getCourseId()) {
	                	// System.out.println(course.getId() == enrolment.getCourseId());
	                     coursesForStudent.add(course);
	                 }
	             }
	         }
	     }
	    	System.out.println("--------------------------------------------------------------------------------");
	    	System.out.println(student.getfirstName()+" "+student.getlastName()+" Enroled in follwoing courses");
	    	System.out.println("--------------------------------------------------------------------------------");
	    	
	    	
	    	for (int i = 0; i < coursesForStudent.size(); i++) {
	         System.out.println(
	         		coursesForStudent.get(i).getTitle()+","+
	         		coursesForStudent.get(i).getEnrolmentFee());
	     }

	 }
	 
	 public void printAllEnrolments() {
		 
	 }
	 // get student in courses
	 public void getStudentsForCourse(Course course) {
	     List<Student> studentsForCourse = new ArrayList<>();
	     for (Enrolment enrolment : enrolments) {
	         if (enrolment.getCourseId() == course.getId()) {
	             for (Student student : students) {
	                 if (student.getId() == enrolment.getStudentId()) {
	                     studentsForCourse.add(student);
	                 }
	             }
	         }
	     }
	    	System.out.println("--------------------------------------------------------------------------------");
	    	System.out.println("Enroled Students in "+course.getTitle()+"  courses");
	    	System.out.println("--------------------------------------------------------------------------------");
	     for (int i = 0; i < studentsForCourse.size(); i++) {
	         System.out.println(
	         		studentsForCourse.get(i).getfirstName()+" "+
	         		studentsForCourse.get(i).getlastName());
	     }
	     
	 }
	 
	 
	 // return enrolments between date range
	 public void enrolmentsbetweenDates(LocalDate sdate) throws ParseException {
		 System.out.println("--------------------------------------------------------------------------------");
		 System.out.println("Enrolments from" + sdate);
		 System.out.println("--------------------------------------------------------------------------------");
		 for (Enrolment enrolment : enrolments) {
			 LocalDate enrolmentDate = enrolment.getEnrolmentDate();
			 if (enrolmentDate.compareTo(sdate) >= 0 && enrolmentDate.compareTo(LocalDate.now()) <= 0) {
				 System.out.println("Enrolment Date: " + enrolment.getEnrolmentDate() + ", Student: " + enrolment.getStudentId() + ", Course: " + enrolment.getCourseId());
			 }
		 }
	 }
}

	
	
	
	
	



