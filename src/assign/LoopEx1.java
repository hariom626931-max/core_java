package assign;
//print a muntiplication tableof a give no. 
public class LoopEx1 {
	public static void main (String []args) {
		java.util.Scanner sc=new java.util.Scanner(System.in);
		System.out.println("Enter num n");
		int n=sc.nextInt();
		for(int i=1; i<=10; i++) {
			System.out.println(n+ "*" +i+ " = "+i*n);
		}
		
		sc.close();
	}

}
