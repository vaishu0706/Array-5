//print odd row sum

import java.util.*;
class PrintOddRowSum {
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
			
			int sum = 0;		
			for(int j=0; j<arr[i].length; j++) {
	
				if((i+1)%2!=0) {
					sum += arr[i][j];
				}
			}

			if(sum!=0) {
			System.out.println(sum);
			}
		}


	}
}
