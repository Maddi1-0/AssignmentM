package Assignment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Collection;
import java.text.ParseException;
import java.util.Date;


public class Student {
	  private int id;
	  private String firstName;
	  private String lastName;
	  private String phoneNumber;
	  
	  
	  public Student(int id, String firstName, String lastName, String phoneNumber) {
	      this.id = id;
	      this.firstName = firstName;
	      this.lastName = lastName;
	      this.phoneNumber = phoneNumber;
	  }
	  

	  public String getfirstName() {
	      return firstName;
	  }
	  public String getlastName() {
	      return lastName;
	  }
	  
	  public String getPhoneNumber() {
	      return phoneNumber;
	  }

	  public void setPhoneNumber(String phoneNumber) {
	      this.phoneNumber = phoneNumber;
	  }

	  public int getId() {
	      return id;
	  }

	  public void setId(int id) {
	      this.id = id;
	  }


}
