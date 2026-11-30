package oops.Exception;

import java.io.File;
import java.io.IOException;

public class CreateFile {

	public static void main(String[] args) {
		try {
			File f=new File("student.text");
			if(f.createNewFile()) {
				System.out.println("File Created Sucessfully");
			}else {
				System.out.println("File Already exists");
			}
		}catch(IOException e) {
			System.out.println("Error Occurred");
			e.printStackTrace();
		}
		

	}

}
