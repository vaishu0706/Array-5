//print the Products of primary diagonal element

import java.util.*;
class ProductOfPrimaryDiagonalElements {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row ");
		int row = sc.nextInt();

		int arr[][] = new int[row][row];

		System.out.println("Enter Array Elements");
		for(int i=0; i<arr.length; i++) {
			
			for(int j=0; j<arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}

		int product = 1;
		for(int i=0; i<arr.length; i++) {
			
			for(int j=0; j<arr[i].length; j++) {
			
				if(i==j) {
					product *= arr[i][j];
				}	

			}
		}
		
		System.out.println("Product :" + product);
	}
}
