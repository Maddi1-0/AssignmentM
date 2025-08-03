package Assignment;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;





public class Enrolment {
	private int studentId;
	 private int courseId;
	 private LocalDate enrolmentDate;
	 
	 
	 
	 public Enrolment(int studentId, int courseId, LocalDate enrolmentDate) {
	     this.studentId = studentId;
	     this.courseId = courseId;
	     this.enrolmentDate = LocalDate.now();
	 }

	 

	public int getStudentId() {
	     return studentId;
	 }

	 public void setStudentId(int studentId) {
	     this.studentId = studentId;
	 }

	 public int getCourseId() {
	     return courseId;
	 }

	 public void setCourseId(int courseId) {
	     this.courseId = courseId;
	 }

	 public LocalDate getEnrolmentDate() {
	     return enrolmentDate;
	 }

	 public void setEnrolmentDate(LocalDate enrolmentDate) {
	     this.enrolmentDate = enrolmentDate;
	 }
	
	 
	 public void printDetails() {
		 System.out.println("The student with Id number: " + studentId + " has been enrolled in course: " + courseId ); 
	 }

}
