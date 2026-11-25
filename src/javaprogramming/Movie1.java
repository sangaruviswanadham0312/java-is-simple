package javaprogramming;

public class Movie1 {
	String movieName;
	String language;
	double ticketPrice;
	Movie1(String movieName,String language,double ticketPrice){
		this.movieName=movieName;
		this.language=language;
		this.ticketPrice=ticketPrice;
	}
	Movie1(Movie1 m){
		this.movieName=m.movieName;
		this.language=m.language;
		this.ticketPrice=m.ticketPrice;
	}
    void displayMovieDetails() {
    	System.out.println("Movie Name:"+movieName);
    	System.out.println("Movie Language:"+language);
    	System.out.println("Movie Ticket Price:"+ticketPrice);
    }
	public static void main(String[] args) {
		Movie1 m1=new Movie1("pushpa","Telugu",350);
		System.out.println("--------MOVIE=1----------");
		m1.displayMovieDetails();
		Movie1 m2=new Movie1(m1);
		m2.language="Hindi";
		m2.ticketPrice=400;
		System.out.println("--------MOVIE=2----------");
		m2.displayMovieDetails();

	}

}
