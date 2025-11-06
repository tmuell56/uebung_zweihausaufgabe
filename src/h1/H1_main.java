package h1;

import java.util.Scanner;

public class H1_main {
	
	
	public static void main(String[] args) {
		int z; 
		Scanner s = new Scanner(System.in);
		z = s.nextInt();
		if(z<11) {
			System.out.print(z);
		}
		if(z>10) {
			z = z-10;
			System.out.print(z);
		}
		
	}

}
