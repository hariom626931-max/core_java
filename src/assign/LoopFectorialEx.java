package assign;
//print the factorial of a given number
public class LoopFectorialEx {
   public static void main(String []args) {
	   java.util.Scanner sc=new java.util.Scanner(System.in);
	   System.out.println("Enter the number n");
	   int n=sc.nextInt();
	   int fact=1;
	   for(int i=1; i<=n; i++) {
		   fact*=i;
	   }
	   System.out.println("factorial of num:"+fact);
	   
	   sc.close();
   }
}
