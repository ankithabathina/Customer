package NumericalQuestions;

public class Example02 {

	public static boolean main(String[] args) {
		int num=11;
		boolean status=true;
		if(num<1)
		{
			return false;
		}
		for(int i=2;i<num/2;i++)
		{
			if(num%i==0)
			{
				status= false;
			}
			
		}
		return status;

	}

}
