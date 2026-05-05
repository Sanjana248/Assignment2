package DigitalLocker;
 
public class DigiLocker {
	private int originalCode;
	private int transformedSum;
	private int finalValue;
	private String securityLevel;
	private boolean hiddenTrigger;
	
	private int [] transformedSeqence;
 
	public int getOriginalCode() {
		return originalCode;
	}
 
	public void setOriginalCode(int originalCode) {
		this.originalCode = originalCode;
	}
 
	public int getTransformedSum() {
		return transformedSum;
	}
 
	public void setTransformedSum(int transformedSum) {
		this.transformedSum = transformedSum;
	}
 
	public int getFinalValue() {
		return finalValue;
	}
 
	public void setFinalValue(int finalValue) {
		this.finalValue = finalValue;
	}
 
	public String getSecurityLevel() {
		return securityLevel;
	}
 
	public void setSecurityLevel(String securityLevel) {
		this.securityLevel = securityLevel;
	}
 
	public boolean isHiddenTrigger() {
		return hiddenTrigger;
	}
 
	public void setHiddenTrigger(boolean hiddenTrigger) {
		this.hiddenTrigger = hiddenTrigger;
	}
 
	public int[] getTransformedSeqence() {
		return transformedSeqence;
	}
 
	public void setTransformedSeqence(int[] transformedSeqence) {
		this.transformedSeqence = transformedSeqence;
	}
	
	
	public boolean analizeSecureCode(int code) {
		if(code <= 0) {
			System.out.println("Error: Need to be positive integer!!");
			return hiddenTrigger;
		}
		
		setOriginalCode(code);
		
		int temp = code;
		int sum = 0;
		boolean has5 = false;
		int [] tempDigits = new int[String.valueOf(code).length()];
		int count = 0;
		
		while(temp>0) {
			int digit = temp % 10;
			if(digit == 5) has5 = true;
			int transformed = (digit % 2 == 0)? digit * digit : digit * digit* digit;
			tempDigits[count++] = transformed;
			sum += transformed;
			temp /= 10;
				
			}
		transformedSeqence = new int[count];
		for(int i = 0;i<count;i++) {
			transformedSeqence[i] = tempDigits[count-1-i];
		}
		
		transformedSum = sum;
		finalValue = (sum % 2 == 0) ? sum /2 : sum *3 + 1;
		
		if(finalValue <= 50) {
			securityLevel = "Weak";
		}else if(finalValue <= 150) {
			securityLevel = "Moderate";
		}else if(finalValue <=300) {
			securityLevel = "Strong";
		}else {
			securityLevel = "UltraStrong";
		}
		hiddenTrigger = has5;
		
		return true;
	}
	
	public void displayReport() {
		System.out.println("Original Code: " + originalCode);
		
		System.out.print("Tranformed Sequence: ");
		for(int i = 0;i< transformedSeqence.length;i++) {
			System.out.print(transformedSeqence[i]);
			if(i< transformedSeqence.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println();
		
		System.out.println("Transformed Sum: " + transformedSum + " Final Value: " + finalValue);
		System.out.println("Secuity Level: " + securityLevel);
		if(hiddenTrigger) {
			System.out.println("Hidden Security Trigger Activated!!");
		}
	}
}
 