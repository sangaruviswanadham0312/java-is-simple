package oops.Exception;

import java.io.FileWriter;
import java.io.IOException;

public class WriteStudent {

	public static void main(String[] args) {
	try {
		FileWriter fw=new FileWriter("student.txt");
		fw.write("Stident Name:Viswanadham");
		fw.write("RollNumber:24A51F0048");
		fw.write("Age:22");
		fw.write("Course:MCA");
		fw.close();
		System.out.println("Student Details Written Sucessfully");
	}catch(IOException e) {
		System.out.println("An Error Occurd");
	}

	}

}
