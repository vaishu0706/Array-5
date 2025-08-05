//print the elements which is divisible by 3

import java.util.*;
class DivisibleElements {
	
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

		for(int i=0; i<arr.length; i++) {
			
			for(int j=0; j<arr[i].length; j++) {
				
				if(arr[i][j]%3==0) {
					System.out.println("Elements are : "arr[i][j]);
				}

			}
		}
	}
}
