package Assignment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



import java.util.Collection;
import java.text.ParseException;


public class Course {
	 private int id;
	 private String title;
	 private float enrolmentFee;
	 
	 public Course( int id, String title, float enrolmentFee) {
	     this.id = id;
	     this.title = title;
	     this.enrolmentFee = enrolmentFee;
	 }

	 public String getTitle() {
	     return title;
	 }

	 public void setTitle(String title) {
	     this.title = title;
	 }

	 public double getEnrolmentFee() {
	     return enrolmentFee;
	 }

	 public void setEnrolmentFee(float enrolmentFee) {
	     this.enrolmentFee = enrolmentFee;
	 }

	 public int getId() {
	     return id;
	 }

	 public void setId(int id) {
	     this.id = id;
	 }

}
