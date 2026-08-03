package dsa_codingg.pattern;


/*
 * 
 * Printing Pattern 1
*****
*****
*****
*****
*****
Printing Pattern 2
*
**
***
****
*****
Printing Pattern 3
1 
1 2 
1 2 3 
1 2 3 4 
1 2 3 4 5 
Printing Pattern 4
1 
2 2 
3 3 3 
4 4 4 4 
5 5 5 5 5 
Printing Pattern 5
* * * * * 
* * * * 
* * * 
* * 
* 
Printing Pattern 6
1 2 3 4 5 
1 2 3 4 
1 2 3 
1 2 
1 
    *    
   ***   
  *****  
 ******* 
*********
*********
 ******* 
  *****  
   ***   
    *    
*
**
***
****
*****
****
***
**
*
Printing Pattern 11
1  
0  1  
1  0  1  
0  1  0  1  
1  0  1  0  1  
1       1
12     21
123   321
1234 4321
1234554321
Printing Pattern 13
1 
2 3 
4 5 6 
7 8 9 10 
11 12 13 14 15 
A 
A B 
A B C 
A B C D 
A B C D E 
A B C D E 
A B C D 
A B C 
A B 
A 

 */
public class Pattern2 {
	
	public static void main(String args[]) {
		int n = 5;
		
		printPattern1(n, "Pattern_1");
		System.out.println("########################################");
		printPattern2(n, "Pattern_2");
		System.out.println("########################################");
		printPattern3(n, "Pattern_3");
		System.out.println("########################################");
		printPattern4(n, "Pattern_4");
		System.out.println("########################################");
		printPattern5(n, "Pattern_5");
		System.out.println("########################################");
		printPattern6(n, "Pattern_6"); // diamond stars
		System.out.println("########################################");
		printPattern7(n, "Pattern_7"); // diamond stars
		System.out.println("########################################");
		printPattern8(n, "Pattern_8");
		System.out.println("########################################");
		printPattern9(n, "Pattern_9");
		System.out.println("########################################");
		printPattern10(n, "Pattern_10");
		System.out.println("########################################");
		printPattern11(n, "Pattern_11");
		System.out.println("########################################");
		printPattern12(n, "Pattern_12");
	}
	
	private static void printPattern12(int n, String str) {
		// TODO Auto-generated method stub
		System.out.println(str);
		
		for(int i=0; i<n; i++) {
			
			for(char ch = 'A'; ch <= 'A' +i; ch++) {
				System.out.print(ch + " ");
			}
			
			System.out.println();
		}
		
	}

	private static void printPattern11(int n, String str) {
		// TODO Auto-generated method stub
		System.out.println(str);
		int count = 1;
		for(int i=1; i<=n; i++) {
			
			for(int j=1; j<=i; j++) {
				System.out.print(count++ +" ");
			}
			
			System.out.println();
		}
	}

	private static void printPattern10(int n, String str) {
		// TODO Auto-generated method stub
		System.out.println(str);
		for(int i=1; i<=n; i++) {
			
			// number
			for(int j=1; j<=i; j++){
				System.out.print(j);
			}
			
			// spaces
			for(int j=1; j<((2*n) - (2*i)); j++) {
				System.out.print(" ");
			}
			
			// number
			for(int j=i; j>0; j--) {
				System.out.print(j);
			}
			System.out.println();
		}
		
	}

	private static void printPattern9(int n, String str) {
		// TODO Auto-generated method stub
		System.out.println(str);
		int start = 1;
		for(int i=0; i<n; i++) {
			
			if(i % 2 == 0) start = 1;
			else start = 0;
			
			for(int j=0; j<=i; j++) {
				System.out.print(start+ " ");
				
				// flip from 0 -> 1 or 1 -> 0
				start = 1 - start;
			}
			
			System.out.println();
			
		}
		
	}

	private static void printPattern8(int n, String str) {
		// TODO Auto-generated method stub
		System.out.println(str);
		
		for(int i=1; i<=(2*n)-1; i++) {
			int stars = i;
			if(i>n) stars = (2*n) - i;
			for(int j=1; j<=stars; j++) {
				System.out.print("*");
			}
			
			System.out.println();
		}
		
		System.out.println();
		
		
	}

	private static void printPattern7(int n, String str) {
		System.out.println(str);
		
		for(int i=0; i<n; i++) {
			
			// space
			for(int j=1; j<=i; j++) {
				System.out.print(" ");
			}
			
			// stars
			for(int j=1; j<=(2*n)-(2*i+1); j++) {
				System.out.print("*");
			}
			
			// space
			for(int j=1; j<=i; j++) {
				System.out.print(" ");
			}
			
			System.out.println();
			
		}
		
	}

	private static void printPattern6(int n, String str) {
		
		System.out.println(str);
		
		for(int i=0; i<n; i++) {
			
			// spaces
			for(int j=1; j<=(n-1)-i; j++) {
				System.out.print(" ");
			}
			// stars
			for(int j=1; j<=(2*i)+1; j++) {
				System.out.print("*");
			}
			
			// spaces
			for(int j=1; j<=(n-1)-i; j++) {
				System.out.print(" ");
			}
			
			System.out.println();
		}
		
	}
	
	private static void printPattern5(int n, String str) {
		System.out.println(str);
		
		for(int i=0; i<n; i++) {
			for(int j=1; j<=(n-i); j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
	}

	private static void printPattern4(int n, String str) {
		System.out.println(str);
		
		for(int i=1; i<=n; i++) {
			
			for(int j=1; j<=i; j++) {
				
				System.out.print(i+" ");
			}
			System.out.println();
		}
	}
	
	private static void printPattern3(int n, String str) {
		System.out.println(str);
		
		for(int i=1; i<=n; i++) {
			
			for(int j=1; j<=i; j++) {
				System.out.print(j);
			}
			
			System.out.println();
		}
	}
	
	
	private static void printPattern2(int n, String str) {
		System.out.println(str);
		
		for(int i=0; i<n; i++) {
			
			for(int j=0; j<=i; j++) {
				System.out.print("*");
			}
			
			System.out.println();
		}
	}

	private static void printPattern1(int n, String str) {
		// TODO Auto-generated method stub
		System.out.println(str);
		for(int i = 0; i<n; i++) {
			for(int j=0; j<n; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	

}
