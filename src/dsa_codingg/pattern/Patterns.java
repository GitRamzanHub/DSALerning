package dsa_codingg.pattern;

public class Patterns {
	
	public static void main(String[] args) {
		
		int n = 5;
		
//		printPattern1(n, "Printing Pattern 1");
//		printPattern2(n, "Printing Pattern 2");
//		printPattern3(n, "Printing Pattern 3");
//		printPattern4(n, "Printing Pattern 4");
//		printPattern5(n, "Printing Pattern 5");
//		printPattern6(n, "Printing Pattern 6");
//		printPattern7(n, "Printing Pattern 7");
//		printPattern8(n, "Printing Pattern 8");
//		
//		printPattern9(n, "Printing Pattern 9");
//		
//		printPattern11(n, "Printing Pattern 11");
//		
//		printPattern12(n, "Printing Pattern 12");
//		
//		printPattern13(n, "Printing Pattern 13");
//		
//		printPattern14(n, "Prining Pattern 14");
//		
		printPattern15(n, "Prining Pattern 15");
		
	} 
	
	/*
	 * 1
	 * 2 3
	 * 4 5 6
	 * 7 8 9 10
	 * 11 12 13 14 15 
	 * 
	 */
	
	/*
	 * A B C D E F
	 * A B C D E
	 * A B C D
	 * A B C
	 * A B
	 * A
	 */
	public static void printPattern15(int n, String msg) {
		for(int i=0; i<n; i++) {
			for(char ch='A'; ch<='A'+(n-i-1);ch++) {
				System.out.print(ch+" ");
			}
			
			System.out.println();
		}
	}
	
	public static void printPattern14(int n, String msg) {
		for(int i=0; i<n; i++) {
			
			for(char ch = 'A'; ch <='A'+i; ch++) {
				System.out.print(ch+" ");
			}
			
			System.out.println();
		}
	}
	
	public static void printPattern13(int n, String msg) {
		
		System.out.println(msg);
		int count = 1;
		for(int i=1; i<=n; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print(count++ +" ");
			}
			
			System.out.println();
		}
		
	}
	public static void printPattern12(int n, String msg) {
		
		int space = 2 * (n-1);
		for(int i=1; i<=n; i++) {
			
			// number
			for(int j=1; j<=i; j++) {
				System.out.print(j);
			}
			
			// space
			for(int j=1; j<space; j++) {
				System.out.print(" ");
			}
			
			
			// number
			for(int j=i; j>=1; j--) {
				System.out.print(j);
			}
			System.out.println();
			
			space -= 2;
		}
		
	}
	public static void printPattern11(int n, String msg) {
		System.out.println(msg);
		
		int start = 1;
		
		for(int i=0; i<n; i++) {
			if(i%2 == 0) start = 1;
			else start = 0;
			
			for(int j=0; j<=i; j++) {
				System.out.print(start + "  ");
				
				start = 1 - start;
			}
			
			System.out.println();
		}
	}
	public static void printPattern9(int n, String msg) {
		for(int i=1; i<=(n*2)-1; i++) {
			int stars = i;
			
			if(i > n) stars = (2*n) - i;
			
			for(int j=1; j<=stars; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public static void printPattern8(int n, String msg) {
		//System.out.println(msg);
		for(int i=0; i<n; i++) {
			// space
			for(int j=0; j<i; j++) {
				System.out.print(" ");
			}
			
			// stars
			for(int j=0; j<2*n - (2*i + 1); j++) {
				System.out.print("*");
			}
			
			
			//space
			for(int j=0; j<i; j++) {
				System.out.print(" ");
			}
			
			System.out.println();
		}
	}
	public static void printPattern7(int n, String msg) {
		//System.out.println(msg);
		for(int i=0; i<n; i++) {
			// space
			for(int j=0; j<(n-i-1); j++) {
				System.out.print(" ");
			}
			// star
			
			for(int j=0; j<(2*i+1); j++) {
				System.out.print("*");
			}
			
			// space
			for(int j=0; j<(n-i-1); j++) {
				System.out.print(" ");
			}
			
			System.out.println();
		}
	}
	
	public static void printPattern6(int n, String msg) {
		System.out.println(msg);
		for(int i=1; i<=n; i++) {
			for(int j=1; j<=(n-i)+1; j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
	
	public static void printPattern5(int n, String msg) {
		System.out.println(msg);
//	    for (int i = n; i >= 1; i--) {
//	      for (int j = 1; j <= i; j++) {
//	        System.out.print("* ");
//	      }
//	      System.out.println();
//	    }
		for(int i=1; i<=n; i++) {
			for(int j=0; j<n-i+1; j++) {
				System.out.print("* ");
			}
			
			System.out.println();
		}
	  }

	  public static void printPattern4(int n, String msg) {
		  System.out.println(msg);
	    for (int i = 1; i <= n; i++) {
	      for (int j = 1; j <= i; j++) {
	        System.out.print(i + " ");
	      }
	      System.out.println();
	    }
	  }

	  public static void printPattern3(int n, String msg) {
		  System.out.println(msg);
	    for (int i = 1; i <= n; i++) {
	      for (int j = 1; j <= i; j++) {
	        System.out.print(j + " ");
	      }
	      System.out.println();
	    }

	  }

	  public static void printPattern2(int n, String msg) {
		System.out.println(msg);
	    for (int i = 0; i < n; i++) {
	      for (int j = 0; j <= i; j++) {
	        System.out.print("*");
	      }
	      System.out.println();
	    }

	  }

	  public static void printPattern1(int n, String msg) {
		  System.out.println(msg);
		  for (int i = 0; i < n; i++) {
		      for (int j = 0; j < n; j++) {
		        System.out.print("*");
		      }
	      System.out.println();
	    }
	  }
}
