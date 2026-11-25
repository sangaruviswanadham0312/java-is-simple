package oops;
abstract class Payment1{
	abstract void  makepayment() ;
	void displayMessage() {
		System.out.println("Welcome to payment System");
	}
}
class UPIPayment1 extends Payment1{
	@Override
	void makepayment() {
		System.out.println("Payment Done through UPI");
	}
}
class CreditCard extends Payment1{
	@Override
	void makepayment() {
	System.out.println("Payment Done through Credit Card");	
	}
}
class NetBanking extends Payment1{
	@Override
	void makepayment() {
		System.out.println("Payment Done through Net Banking");
	}
}

public class TestPayment {

	public static void main(String[] args) {
         Payment1 p;
         p=new UPIPayment1();
         p.displayMessage();
         p.makepayment();
         p=new CreditCard();
         p.displayMessage();
         p.makepayment();
         p=new NetBanking();
         p.displayMessage();
         p.makepayment();

	}

}
