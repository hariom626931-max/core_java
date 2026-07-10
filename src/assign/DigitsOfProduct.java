package assign;
//print the product of digits of a given num
public class DigitsOfProduct {
	   public static void main(String[]arg) {
		   java.util.Scanner sc=new java.util.Scanner(System.in);
		   
		   int n=sc.nextInt();
		   int prod=0;
		   int rem=0;
		   
		   if (n<0) 
			   break;
		    else {
			   rem=n%10;
			   
			   prod*=rem;
			   
			   n=n/10;
		   }System.out.println("digits of sum:"+prod);
	
		   sc.close();
	}
}

