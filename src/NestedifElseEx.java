//wap to check whether a no. is positive ,
//negative or zero . if the number is positive 
//Also print whether its even or odd.

public class NestedifElseEx {
	public static void main (String []args){
	java.util.Scanner sc=new java.util.Scanner(System.in);
	
	System.out.println("enter a no.");
    int	n=sc.nextInt();
    
    if (n>0) {
    	   System.out.println("no. is positive");
    	   if (n%2==0) {
    		   System.out.println("num is even");
    	   }else {System.out.println("num is odd" );}
    }else if(n<0) {
    	   System.out.println("no.is nagative");
    	   
    }else {
    	   System.out.println("no. is zero");
    }
    sc.close();
	}
}

