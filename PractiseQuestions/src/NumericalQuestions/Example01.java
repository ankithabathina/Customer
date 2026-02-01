package NumericalQuestions;

public class Example01 {

	public static void main(String[] args) {
		// palindome---->121---->121
		int num=123;
		int temp=num;
		int rev=0;
		while(num >0)
		{
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		if(temp==rev)
		{
			System.out.println("palindrome");
		}
		else
		{
			System.out.println("not a palindrome");
		}
}
}
