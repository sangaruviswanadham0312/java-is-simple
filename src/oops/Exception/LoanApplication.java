package oops.Exception;

import java.util.Scanner;
public class LoanApplication {
    String name;
    double monthlyIncome;
    int cibil;
    LoanApplication(String name, double monthlyIncome, int cibil) {
        this.name = name;
        this.monthlyIncome = monthlyIncome;
        this.cibil = cibil;
    }
    void checkeligibility() throws LoanEligibilityException, LowcibilException {
        if (monthlyIncome < 25000) {
            throw new LoanEligibilityException(
                "Applicant is not eligible for loan approval");
        }
        if (cibil < 700) {
            throw new LowcibilException("CIBIL Score is low");
        }
        System.out.println("Loan Application Submitted Successfully");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Applicant Name:");
        String name = sc.nextLine();
        System.out.println("Enter Monthly Income:");
        double income = sc.nextDouble();
        System.out.println("Enter CIBIL Score:");
        int cibil = sc.nextInt();
        LoanApplication obj = new LoanApplication(name, income, cibil);
        try {
            obj.checkeligibility();
        }
        catch (LoanEligibilityException e) {
            System.out.println(e.getMessage());
        }
        catch (LowcibilException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
