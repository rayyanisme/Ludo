package Ludo;
import Player.*;
public class Ludo {
	
	public static String Check(String A,String B)
	{
		if(A.equals("no") ||B.equals("no"))
		{
			
			if(B.equals("no")) System.out.println("Player B has won");
			else System.out.println("Player A has won");
			 return "break";
		}
		else return "no";
	}
 	
	public static void main(String []args)
	{
		Player_A A=new Player_A();
		Player_A A1=new Player_A(2,11);
		Player_A A2=new Player_A(5,11);
		Player_A A3=new Player_A(2,14);
		Player_A A4=new Player_A(5,14);
		
		Player_B B=new Player_B();
		Player_B B1=new Player_B(2,2);
		Player_B B2=new Player_B(5,2);
		Player_B B3=new Player_B(2,5);
		Player_B B4=new Player_B(5,5);
		
//		
//		System.out.println("Initialize x:"+B1.x);
//		System.out.println("Initialize y:"+B1.y);
		
		System.out.println("The game has Started");
		
		String AcanPlay="yes";
		String BcanPlay="yes";
		boolean booleanloop=true;
		
		while(booleanloop)
		{
			String check;
			if(AcanPlay=="yes")
			{
				AcanPlay=A.Execute(A1,A2,A3,A4);
			}
			
			System.out.println("Position:  A1:"+A1.x+","+A1.y+"   A2:"+A2.x+","+A2.y+"  A3:"+A3.x+","+A3.y+"  A4:"+A4.x+","+A4.y+" ");
			
			check=Check(AcanPlay,BcanPlay);
			if(check=="break") break;
			
			if(BcanPlay=="yes")
			{
				BcanPlay=B.Execute(B1,B2,B3,B4);
			}
			System.out.println("Position:  B1:"+B1.x+","+B1.y+"   B2:"+B2.x+","+B2.y+"  B3:"+B3.x+","+B3.y+"  B4:"+B4.x+","+B4.y+" ");
			check=Check(AcanPlay,BcanPlay);
			if(check=="break") break;
	
		    
		
	}
		
	}
	
	

}
