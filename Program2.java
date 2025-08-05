//print sum of Array 

import java.util.*;
class PrintSum {
		
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row ");
		int row = sc.nextInt();

		System.out.println("Enter Column ");
		int col = sc.nextInt();

		int arr[][] = new int[row][col];

		System.out.println("Enter Array Elements:");
		for(int i=0; i<arr.length; i++) {
			
			for(int j=0; j<arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}

		int sum = 0;
		for(int i=0;i<arr.length;i++) {
		
			for(int j=0; j<arr.length; j++) {
				sum += arr[i][j];
			}
		}
		System.out.println("Sum - " + sum);
	}
}
