
public class Ifelseif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		java.util.Scanner sc=new java.util.Scanner(System.in);
		System.out.println("Enter your age");
		int age=sc.nextInt();
		if (age<0 || age>120) {
			System.out.println("invalid age");
		}else if (age<4){
			System.out.println("you are infant");
			
		}else if (age<13){
			System.out.println("you are child");
			
		}else if (age<19){
			System.out.println("you are Teenager");
			
		}else if (age<50){
			System.out.println("you are adult");
			
		}else if (age<80){
			System.out.println("you are oldage");
			
		}else {
			System.out.println("bojj kam karo ab");
		}

       System.out.println("thank you");


      sc.close();
	}

}
