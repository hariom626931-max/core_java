package assign;
//print the sum of squers of first n natural number
public class LoopSquarEx {
	public static void main(String[] agrs) {
   java.util.Scanner sc=new java.util.Scanner(System.in);
   System.out.println("Enter value of n");
	int n=sc.nextInt();
	int sum=0;
	for(int i=1; i<=n; i++) {
		
		sum+=i*i;
	}
	System.out.println("sum of squars of num :"+sum);
	
	sc.close();
	}
}
