package oops.Exception;
class InvalidVoterIdException extends Exception{
	InvalidVoterIdException(String msg){
		super(msg);
	}
}
class MinimumAgeException extends Exception{
	MinimumAgeException(String msg){
		super(msg);
	}
}

public class VoterRegistration {
	int voterId;
	String name;
	int age;
	VoterRegistration(int voterId,String name,int age){
		this.voterId=voterId;
		this.name=name;
		this.age=age;
	}
	void register() throws InvalidVoterIdException,MinimumAgeException{
		if(String.valueOf(voterId).length()!=6) {
			throw new InvalidVoterIdException("Voter Id must Contain 6 digits");
		}
		if(age<18) {
			throw new MinimumAgeException("Minimum age must be 18 years");
		}
		if(name==null) {
			throw new NullPointerException("Name Cannot be Null");
		}
		System.out.println("Vote Successfully Captured");
	}

	public static void main(String[] args) throws MinimumAgeException {
		VoterRegistration v=new VoterRegistration(123498,"Vishwa",20);
try {
	v.register();
}catch(InvalidVoterIdException e) {
	System.out.println(e.getMessage());
}catch(MinimumAgeException e) {
	System.out.println(e.getMessage());
}catch(NullPointerException e) {
	System.out.println(e.getMessage());
}
	}

}
