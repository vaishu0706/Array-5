//print sum of column

import java.util.*;
class PrintColumnSum {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter row:");
		int row = sc.nextInt();

		int arr[][] = new int[row][row];

		System.out.println("Enter Array Elements ");
		for(int i=0; i<arr.length; i++) {
			
			for(int j=0; j<arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}

		for(int i=0; i<arr.length; i++) {
			
			int sum = 0;
			for(int j=0; j<arr[i].length; j++) {
				
				sum += arr[j][i];
			}
		System.out.println(sum);
		}
	}
}
