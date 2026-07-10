
////wap to print 1+2+3+4+5=15
 
 public class Assignment {
	public static void main (String args[]) {

	java.util. Scanner sc=new java.util.Scanner(System.in);
	System.out.println("enter num a");
	int a=sc.nextInt();
	int sum=0 ;
   
	for (int i=1;i<=a;i++) {
		System.out.print(i) ;
		if (i<a) {
			System.out.print("+") ;
		}
		sum+=i;
	}
	
		System.out.println("="+sum );
	
		//System.out.println("1+2+3+4+5="+sum);
	sc.close();
	}

 }
	