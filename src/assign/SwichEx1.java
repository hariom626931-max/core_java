package assign;

public class SwichEx1 {

	public static void main (String []arg) {
		java.util.Scanner sc=new java.util.Scanner(System.in);
		
		System.out.println("Enter the nums");
		int n=sc.nextInt();
		System.out.println("first petern");
		for (int i=1 ; i<=n ; i++) {
			for (int j=1 ; j <=i ; j++) {
			System.out.print(j);
		}System.out.println();
			}
		System.out.println();
		System.out.println("second petern");
		
		for (int i=n ; i>=1 ; i--) {
			for (int j=1 ; j<=i ; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		System.out.println();
		System.out.println("3rd petern");
		
		
		for (int i=n ; i>=1 ; i--) {
			for (int j=1 ; j<=i ; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		for (int i=2 ; i<=n ; i++) {
			for (int j=1 ; j <=i ; j++) {
			System.out.print(j);
		}System.out.println();
			}
		System.out.println();
		System.out.println("4th petern");
		
		
		for (int i=1 ; i<=n ; i++) {
			for (int j=1 ; j <=i ; j++) {
			System.out.print(j);
		}
			System.out.println();
		}
		for (int i=n-1 ; i>=1 ; i--) {
			for (int j=1 ; j<=i ; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		System.out.println();
		
		System.out.println("5th petern");
		for (int i=n; i>=1 ; i--) {
			for(int k=1; k<=n-i; k++) {
				System.out.print(" ");
			}
			for (int j=1 ; j<=i ; j++){
				System.out.print(j);
			}
			System.out.println( );
		}
        System.out.println();
        System.out.println("6th pettern");
        
        for(int i=1; i<=n; i++) {
        	for(int k=1; k<=n-i; k++) {
        		System.out.print(" ");
        	}
        	for (int j=1; j<=i; j++) {
        		System.out.print(j);
        	}System.out.println();
        }
        
		System.out.println();
		System.out.println("7th pettern");
		 
		for( int i=n; i>=1; i--) {
			for (int k=1; k<=n-i; k++) {
				System.out.print(" ");
			}
			for(int j=1; j<=i; j++) {
				System.out.print(j);
			}System.out.println(" ");
		}
		for(int i=2; i<=n; i++) {
			for(int k=1; k<=n-i; k++) {
				System.out.print(" ");
			}
			for(int j=1; j<=i; j++) {
				System.out.print('*');
			}
				System.out.println();
		}
		
		System.out.println();
		System.out.println("8th pettern");
		for(int i=1; i<=n; i++) {
			for(int k=1; k<=n-i; k++) {
				System.out.print(" ");
			}
			for(int j=1; j<=i; j++) {
				System.out.print(j);
			}System.out.println();
		}
		for(int i=n-1; i>=1; i--) {
			for (int k=1 ;k<=n-i; k++) {
				System.out.print(" ");
			}
			for(int j=1; j<=i; j++) {
				System.out.print(j);
			}System.out.println();
		}
		System.out.println();
		System.out.println("9th pettern");
		
		for (int i=1; i<=n; i++) {
			for(int k=1; k<=n-i; k++) {
				System.out.print(" ");
			}
			for(int j=1 ; j<=i; j++) {
				System.out.print(" "+j);
			}System.out.println();
		}
		
		System.out.println();
		System.out.println("10th pettern");
		
		for (int i=n; i>=1; i--) {
			for(int k=1; k<=n-i; k++) {
				System.out.print(" ");
			}
			for(int j=1; j<=i; j++) {
				System.out.print(" "+j);
			}System.out.println();
		}
		System.out.println();
		System.out.println("11th pettern");
		
		for(int i=n; i>=1; i--) {
			for(int k=1; k<=n-i; k++) {
				System.out.print(" ");
			}
			for(int j=1; j<=i; j++) {
				System.out.print(" "+j);
			}System.out.println();
		}
		for (int i=2; i<=n; i++) {
			for(int k=1; k<=n-i; k++) {
				System.out.print(" ");
			}
			for(int j=1; j<=i; j++) {
				System.out.print(" "+j);
			}System.out.println();
		}
		
		System.out.println();
		System.out.println("12th pettern");
		
		for (int i=1; i<=n; i++) {
			for(int k=1; k<=n-i; k++) {
				System.out.print(" ");
			}
			for(int j=1 ; j<=i; j++) {
				System.out.print(" "+j);
			}System.out.println();
		}
		for(int i=n-1; i>=1; i--) {
			for(int k=1; k<=n-i; k++) {
				System.out.print(" ");
			}
			for(int j=1; j<=i; j++) {
				System.out.print(" "+j);
			}System.out.println();
		}

	sc.close();
	}
}
