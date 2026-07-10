
public class IfEx1 {
	public static void main(String[]args) {
		java.util.Scanner sc=new java.util.Scanner(System.in);
		
		
//		if(age <= 18) {
//			System.out.println("You can vote!");
//		} else {
//			System.out.println("You are child!");
//		}
//		
//		
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		if (age>=13 && age<=19) {
		System.out.println("you'r teenager");
		}else {
			System.out.println("you'r not teenager");
		}
		
		System.out.println("thankyou");
		
			sc.close();	
	}

}
