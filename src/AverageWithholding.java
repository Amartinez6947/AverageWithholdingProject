import java.util.Scanner;

public class AverageWithholding {

	public static void main(String[] args) {
		
		Scanner input = new
Scanner(System.in);
		
		double weeklyIncome;
		double taxRate;
		double withholding;
		
		//STEP 1 
		System.out.println("Enter your weekly income:");
		weeklyIncome = input.nextDouble();
		
		//STEP 2
		if (weeklyIncome <500) {
			taxRate = 0.10;
		} else if (weeklyIncome >= 500 && weeklyIncome < 1500) {
			taxRate = 0.15;
		} else if (weeklyIncome >= 1500 && weeklyIncome < 2500) {
			taxRate = 0.20;
		} else {
			taxRate = 0.30;
		}
		
		//STEP 3 
		withholding = weeklyIncome * taxRate;
		
		//STEP 4 
		System.out.println("Weekly Income: $" + weeklyIncome);
		System.out.println("Tax Rate: " + (taxRate * 100) + "%");
		System.out.println("Weekly Tax Withheld: $" + withholding);
		
		input.close();
		
		
		}

	}


