//print the Products of sum of primary and secondary diagonal

import java.util.*;
class ProductOfSumOfPrimaryAndSecondaryDiagonals {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row ");
		int row = sc.nextInt();

		int arr[][] = new int[row][row];

		System.out.println("Enter Array Elements ");
		for(int i=0; i<arr.length; i++) {
			
			for(int j=0; j<arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}

		int primarysum = 0;
		int secondarysum = 0;
		for(int i=0; i<arr.length; i++) {
			
			int l = arr[i].length;
			secondarysum += arr[i][l-i-1];
			for(int j=0; j<arr[i].length; j++) {

				if(i==j) {
					primarysum += arr[i][j];
				} 
				

			}
		}
		
		System.out.println("Product of sum is " + (primarysum*secondarysum));
	}
}
