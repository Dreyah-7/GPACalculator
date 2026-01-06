package application;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class Controller {
	
	//get course names from the text field into an array of course names
	@FXML
	private Button myButton1;
	@FXML 
	private TextField courseNamesTextField;
	private ArrayList<String> courseList = new ArrayList<>();//create an array to store course names

	
	public void submitCourseNames(ActionEvent event) {	
		String input = courseNamesTextField.getText();//create a variable to store the input from the text field
		courseList.add(input);//add the input to the array
		
		for(String element : courseList) {
			System.out.println(element); //print out each element in the arraylist
		}
		
	}
	
	//get course grades from the text field into an array of course grades
	@FXML
	private Button myButton2;
	@FXML 
	private TextField courseGradesTextField;
		
	public void submitCourseGrades(ActionEvent event) {	//grade array
		String input = courseGradesTextField.getText();//create a variable to store the input from the text field
		char [] gradeArray = input.toCharArray();//convert to char array
	
		System.out.print("the grades are: ");
		for(int i = 0; i < gradeArray.length; i++) {
			System.out.print(gradeArray[i] + " ");
		}
		System.out.println();
	}
		
	//get course credits from the text field into an array of course credits
	@FXML
	private Button myButton3;
	@FXML 
	private TextField courseCreditsTextField;
				
	public void submitCourseCredits(ActionEvent event) {	//credit array
		int [] intArray = convertTextFieldToIntArray(courseCreditsTextField); //paas text field to convert textfield to int array
		System.out.println(Arrays.toString(intArray));
		
	}
		
	private int []convertTextFieldToIntArray(TextField courseCreditsTextField ) { //convert the credits to integers
		String input = courseCreditsTextField.getText();//get input from text field
		List<Integer> intList = new ArrayList<>();//create arraylist	
		
		for(char charDigit : input.toCharArray()) {
			try {
				int digit = Integer.parseInt(Character.toString(charDigit));
				intList.add(digit);
			} catch (NumberFormatException e){
				System.err.println("Error parsing characters: " + charDigit);
			}
		}
		
		int[] intArray = new int[intList.size()];
		for(int i = 0; i < intList.size(); i++) {
			intArray[i] = intList.get(i);
		}
		return intArray;
	}
	
	//calculate gpa
	@FXML
	private Label myLabel;
	@FXML
	private Button myButton4;
	public void GPACalculation(ActionEvent e ) {
		
		//get access to grade array
		String input2 = courseGradesTextField.getText();//create a variable to store the input from the text field
		char [] gradeArray2 = input2.toCharArray();//convert to char array
		
		//access to credits array
		int [] creditArray = convertTextFieldToIntArray(courseCreditsTextField);//enter credits textfield to get converted to int array
		
		
		//convert char array to quality points to get the total grade points
		double totalGradePoints = 0;
		double numericGrade = 0;
		for(int i = 0; i < gradeArray2.length; i++) {
			if(gradeArray2[i] == 'A') {
				numericGrade = 4.0 ;
			}
			else if(gradeArray2[i] == 'B') {
				numericGrade = 3.0;
			}
			else if(gradeArray2[i] == 'C') {
				numericGrade = 2.0;
			}
			else if(gradeArray2[i] == 'D') {
				numericGrade = 1.0;
			}
			else if(gradeArray2[i] == 'F') {
				numericGrade = 0.0;
			}			
			totalGradePoints += (numericGrade * creditArray[i]);

		}
		//calculate the total course credits
		int totalCourseCredits = 0;
		for(int i = 0; i < creditArray.length; i++) {
		totalCourseCredits +=  creditArray[i];
		}
		System.out.println("The total credits are " + totalCourseCredits);
		
		//calculate the gpa
		double gpa = totalGradePoints / totalCourseCredits;
		double roundedGPA =  Math.round(gpa * 100.0) / 100.0;
		myLabel.setText("Your Semester GPA is " + roundedGPA);
		
	}
	
	//get current gpa from user
	@FXML
	private Button myButton5;
	@FXML 
	private TextField currentGPATextField;
			
	public void currentGPA(ActionEvent event) {	
		String input = currentGPATextField.getText();
		System.out.println("the current gpa entered is " + input);
	}	
	
	// get current credits from user
	@FXML
	private Button myButton6;
	@FXML 
	private TextField currentCreditsTextField;
			
	public void currentCredits(ActionEvent event) {			
		String input = currentCreditsTextField.getText();
		System.out.println("the current credits are " + input);
	}
	
	//calculate cumulative gpa
	@FXML
	private Label myLabel2;
	@FXML
	private Button myButton7;
	
	public void cumulativeGPA(ActionEvent e ) {		
		//get access to grade array
		String input2 = courseGradesTextField.getText();//create a variable to store the input from the text field
		char [] gradeArray2 = input2.toCharArray();//convert to char array
		
		//access to credits array
		int [] creditArray = convertTextFieldToIntArray(courseCreditsTextField);//enter credits textfield to get converted to int array
		
		//convert current credits text field into integer
		int previousCredits = Integer.parseInt(currentCreditsTextField.getText());
		
		//convert current gpa text field into double
		double previousGPA = Double.parseDouble(currentGPATextField.getText());
		
		//convert char array to quality points to get the total grade points
		double totalGradePoints = 0;
		double numericGrade = 0;
		for(int i = 0; i < gradeArray2.length; i++) {
			if(gradeArray2[i] == 'A') {
				numericGrade = 4.0 ;
			}
			else if(gradeArray2[i] == 'B') {
				numericGrade = 3.0;
			}
			else if(gradeArray2[i] == 'C') {
				numericGrade = 2.0;
			}
			else if(gradeArray2[i] == 'D') {
				numericGrade = 1.0;
			}
			else if(gradeArray2[i] == 'F') {
				numericGrade = 0.0;
			}			
			totalGradePoints += (numericGrade * creditArray[i]);

		}
		//calculate the total course credits
		int totalCourseCredits = 0;
		for(int i = 0; i < creditArray.length; i++) {
		totalCourseCredits +=  creditArray[i];
		}
		
		
		//calculate cumulative gpa
		double previousTotalGradePoints = previousGPA * previousCredits;
		double cummulativeGPA = ( previousTotalGradePoints + totalGradePoints) / (totalCourseCredits + previousCredits);
		double roundedCumalativeGPA =  Math.round(cummulativeGPA * 100.0) / 100.0;
		myLabel2.setText("Your Cumulative GPA Is " + roundedCumalativeGPA);
		System.out.println("Your cumulative credits are " + (previousCredits + totalCourseCredits));

	}
	
	
	
}
