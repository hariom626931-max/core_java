package assign;
//print the reverse of a number
public class ReverseNum {
  public static void main(String[]args) {
	  java.util.Scanner sc=new java.util.Scanner(System.in);
	  System.out.println("Enter value n");
	  int n=sc.nextInt();
	  System.out.println("reverse of num:");
	  for(int i=n; i>=1; i--) {
		
		  System.out.println(i);
	  }
	  
	  sc.close();
  }
}
