//print the sum of Secondary Diagonal Elements

import java.util.*;
class SumOfSeconadryDiagonalElements {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row ");
		int row = sc.nextInt();

		int arr[][] = new int[row][row];

		System.out.println("Enter Array Elements: ");
		for(int i=0; i<arr.length; i++) {
			
			for(int j=0; j<arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}

		int sum = 0;
		for(int i=0; i<arr.length; i++) {
			
			int l = arr[i].length;
			for(int j=0; j<arr[i].length; j++) {
				
				sum = sum + arr[i][l-i-1];

			}
		}
		
		System.out.println(sum);
	}
}
