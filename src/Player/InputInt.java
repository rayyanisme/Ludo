package Player;
import java.util.InputMismatchException;
import java.util.Scanner;
public class InputInt {
	
public static int executeDice()
{
	Scanner sc=new Scanner(System.in);
	int dice=0;
	System.out.println("Enter the dice number:");
	try
	{
	dice=sc.nextInt();
	}
	catch(InputMismatchException e)
	{
		System.out.println("Please input integers only.");
        sc.nextLine();
	}
	if(dice<1 || dice>6 ) 
		{
		System.out.println("Please Enter between 1 to 6");
		return 0;
		
		}
	return dice;
	
}

public static int executeChoice()
{
	Scanner sc=new Scanner(System.in);
	int choice=0;
	System.out.println("Enter the Choice number: ");
	try
	{
	choice=sc.nextInt();
	}
	catch(InputMismatchException e)
	{
		System.out.println("Please input integers only.");
        sc.nextLine();
	}
	if(choice<1 || choice>4 ) 
	{
	System.out.println("Please Enter between 1 to 4");
	return 0;
	
	}
	return choice;
}
public static int execute6()
{  
	Scanner sc=new Scanner(System.in);
	int choice=-1;
	System.out.println("Enter your decision(0 or 1): ");
	try
	{
	choice=sc.nextInt();
	}
	catch(InputMismatchException e)
	{
		System.out.println("Please input integers only.");
        sc.nextLine();
	}
	if(choice<0 || choice>1 ) 
	{
	System.out.println("Please Enter 0 or 1");
	return -1;
	
	}
	return choice;
}

	
	
}	

