//print sum of each row

import java.util.*;
class PrintRowSum {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row ");
		int row = sc.nextInt();

		int arr[][] = new int[row][row];

		for(int i=0; i<arr.length; i++) {
			
			for(int j=0; j<arr[i].length; j++) {
				arr[i][j] = sc.nextInt(); 
			}
		}

		for(int i=0; i<arr.length; i++) {
			
			int sum = 0;
			for(int j=0; j<arr[i].length; j++) {
				sum += arr[i][j];
				
			}
			System.out.println(sum);
		}
	}
}
