package assign;
// print the sum of digits of a num
public class DigitsSum {
   public static void main(String[]arg) {
	   java.util.Scanner sc=new java.util.Scanner(System.in);
	   
	   int n=sc.nextInt();
	   int sum=0;
	   int rem=0;
	   
	   int i=1;
	   int n;while(n) {
		   if(n<=0) {break;}
		   else {
	   
		   rem=n%10;
		   
		   sum+=rem;
		   
		   n=n/10;
	   }System.out.println("digits of sum:"+sum);
	   
	   sc.close();
   }
}
