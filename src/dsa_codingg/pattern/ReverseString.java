package dsa_codingg.pattern;

public class ReverseString {

	public static void main(String[] args) {
		String str = "ABCDXYZ";
		System.out.println("Reverse String : "+reverseString(str));
		/*
		 * 1 
		 * 1 2
		 * 1 2 3
		 * 1 2 3 4
		 * 1 2 3 4 5
		 */
		
		int n = 5;
		
		for(int i=1; i<=n; i++) {
			
			for(int j=1; j<=i; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		
	}
	
	
	public static String reverseString(String str) {
        
		char[] arr = str.toCharArray();
		
		int i = 0;
		int j = arr.length-1 ;
		
		while(i<j) {
			swap(arr, i, j);
			i++;
			j--;
			
		}
		
		return new String(arr);
	}
	
	public static void swap(char[] str, int i, int j) {
		char temp = str[i];
		str[i] = str[j]; 
		str[j] = temp;
	}
}
