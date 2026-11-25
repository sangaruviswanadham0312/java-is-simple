package javaprogramming;

public class King {
	int id;
	String name;
	double salary;
	King(int id,String name,double salary){
		this.salary=salary;
		 this(id,name);

	}
	King(int id,String name){
		
		this.id=id;
		this.name=name;
	}
	void display(int n) {
		if(n==0) {
			return;
		}
		display(n-1); 		
		System.out.println(n);

	}

	public static void main(String[] args) {
		King obj=new King(100,"Sulthan",40000);
		obj.display(8);
		

	}

}
