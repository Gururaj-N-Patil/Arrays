import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num of emps");
		
		String [] arr = new String[sc.nextInt()];
		
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Enter emp name " + (i + 1));
			arr[i] = sc.next();
		}
		
		System.out.print("[");
		for (int i = 0; i <= arr.length-1; i++) 
		{
			System.out.print(arr[i]);
			if (i < arr.length-1)
			{
				System.out.print(", ");
			}
//			else 
//			{
//				System.out.print(arr[i]);
//			}
		}
		System.out.print("]");

	}

}
