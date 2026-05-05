package DigitalLocker;
 
import java.util.Scanner;
 
public class main {
 
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		DigiLocker an = new DigiLocker();
		
		System.out.println("Enter the Security Code: ");
		
		if(sc.hasNextInt()) {
			int code = sc.nextInt();
			if(an.analizeSecureCode(code)) {
				an.displayReport();
			}
			else {
				System.out.println("Invalid input! please enter a valid integer.");
			}
			sc.close();
		}
	}
 
}
 
 