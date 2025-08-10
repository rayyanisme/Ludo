package Ludo;
import java.util.*;
import Player.InputInt;

public class Player_A {
	
	int x;
	int y;
	int  index;
	boolean inGame;
	boolean canMovePound;
	static int dice=0;
	boolean hasFinished;
	int[] path_x;
	int[] path_y;
	
	static int[]path_A_X=  {0,0,0,0,-1,-1,-1,-1,-1,-1,0,0,1,1,1,1,1,1,0,0,0,0,0,2,2,0,0,0,0,0,1,1,1,1,1,1,0,0,-1,-1,-1,-1,-1,-1,0,0,0,0,0,-2,0,0,0,0,0,0};
	static int[] path_A_Y= {-1,-1,-1,-1,-1,0,0,0,0,0,-1,-1,0,0,0,0,0,-1,-1,-1,-1,-1,-1,0,0,1,1,1,1,1,1,0,0,0,0,0,1,1,0,0,0,0,0,1,1,1,1,1,1,0,-1,-1,-1,-1,-1,-2};
	
	Player_A()
	{
		
	}
	
	Player_A(int x,int y)
	{
		this.x=x;
		this.y=y;
		this.index = 0;
	    this.inGame = false;
	    this.canMovePound=false;
	    this.hasFinished=false;	    
	    this.path_x=path_A_X;
	    this.path_y=path_A_Y;	    	
	}
	
	public static void FinishGame(Player_A player)
	{
		if (player.x==9 && player.y==8) player.hasFinished=true;
	}
	
	public static String choosePoundWheninGame(Player_A A1,Player_A A2,Player_A A3,Player_A A4,int dice)
	{
		Scanner sc=new Scanner(System.in);
		int choice;
		boolean canMove = false;
		
		  if (A1.inGame && movePlayer(A1, dice) && !A1.hasFinished) canMove = true;
		  if (A2.inGame && movePlayer(A2, dice) && !A2.hasFinished) canMove = true;
		  if (A3.inGame && movePlayer(A3, dice) && !A3.hasFinished) canMove = true;
		  if (A4.inGame && movePlayer(A4, dice) && !A4.hasFinished) canMove = true;
		  if (!canMove) return null;
		  
		  
		System.out.println("Choose which Pound to Move");
		if(A1.inGame==true && movePlayer(A1,dice) && A1.hasFinished!=true)
		{
			System.out.print("A1 : 1\t");
		}
		if(A2.inGame==true && movePlayer(A2,dice) && A2.hasFinished!=true)
		{
			System.out.print("A2 : 2\t");
		}
		if(A3.inGame==true && movePlayer(A3,dice) && A3.hasFinished!=true)
		{
			System.out.print("A3 : 3\t");
		}
		if(A4.inGame==true && movePlayer(A4,dice) && A4.hasFinished!=true)
		{
			System.out.print("A4 : 4\n");
		}
		System.out.println("Choice: ");
		choice=sc.nextInt();
		
		if (choice == 1 && A1.inGame && A1.canMovePound) return "A1";
		else if (choice == 2 && A2.inGame && A2.canMovePound) return "A2";
		else if (choice == 3 && A3.inGame && A3.canMovePound) return "A3";
		else if (choice == 4 && A4.inGame && A4.canMovePound) return "A4";
		else {
		    System.out.println("Invalid or immovable pound selected. Try again.");
		    return choosePoundWheninGame(A1, A2, A3, A4, dice);
		}
		
	}
	
	public static boolean movePlayer(Player_A player,int dice)
	{
		if (player.index + dice <= 56) 
			{player.canMovePound=true;
			return true;
			}
		else 
			{player.canMovePound=false;
			return false;
			}
		
	}
	
	public static boolean playerMovement(Player_A player, int dice) {
	    if (player.inGame && movePlayer(player,dice)) {
	        for (int i = 0; i < dice; i++) 
	        {
	            player.x += player.path_x[player.index];
	            player.y += player.path_y[player.index];
	            player.index++;
	        }
	        return true; 
	    } else {
	        System.out.println("Can't move this Pound.");
	        return false; 
	    }
	}
	
	public static void PoundMovement(Player_A A1,Player_A A2,Player_A A3,Player_A A4,int dice)
	{
		
		boolean moved = false;

	    while (!moved) {
	        String name = choosePoundWheninGame(A1, A2, A3, A4,dice);
	        if(name==null)
	        {
	        	System.out.println("No Movement possible, Turned Skipped");
	        	break;
	        }

	        switch (name) {
	            case "A1": moved = playerMovement(A1, dice); FinishGame(A1); break;
	            case "A2": moved = playerMovement(A2, dice); FinishGame(A2);break;
	            case "A3": moved = playerMovement(A3, dice); FinishGame(A3);break;
	            case "A4": moved = playerMovement(A4, dice); FinishGame(A4);break;
	            default:
	                System.out.println("Invalid selection. Try again.");
	        }

	        if (!moved) {
	            System.out.println("Please select another valid pound.");
	        }
	    }

	}
	
	
	static public String choosePoundWhenNotinGame(Player_A A1,Player_A A2,Player_A A3,Player_A A4)
	{
		InputInt inputInt=new InputInt();
		int choice=0;
		String name;
		System.out.println("Choose which Pound to take in Game");
		

		
		if(A1.inGame==false)
		{
			System.out.print("A1 : 1\t");
		}
		if(A2.inGame==false)
		{
			System.out.print("A2 : 2\t");
		}
		if(A3.inGame==false)
		{
			System.out.print("A3 : 3\t");
		}
		if(A4.inGame==false)
		{
			System.out.print("A4 : 4\n");
		}
		
		while(choice==0)
		{
		choice=inputInt.executeChoice();
		}
		if(choice==1 && A1.inGame==false) return "A1";
		else if(choice==2 && A2.inGame==false) return "A2";
		else if(choice==3 && A3.inGame==false) return "A3";
		else  if(choice==4 && A4.inGame==false)   return "A4";
		else {System.out.println("Pound Already in Game,Please Choose Another Pound");
		return "Repeat Choice";}
		
	}
	
	public static void whenDecision1(Player_A A1,Player_A A2,Player_A A3,Player_A A4)
	{
		 String name=choosePoundWhenNotinGame(A1,A2,A3,A4);
		
		if(name==null)
		{
			System.out.println("No pound Available to enter.Turn Skipped");
			return;
		}
		if(name.equals("A1")) {A1.inGame=true;A1.x=7;A1.y=14;}
		
		else if(name.equals("A2")) {A2.inGame=true;A2.x=7;A2.y=14;}
		
		else if(name.equals("A3")) {A3.inGame=true;A3.x=7;A3.y=14;}
		
		else if(name.equals("A4")) {A4.inGame=true;A4.x=7;A4.y=14;}
		else if(name.equals("Repeat Choice")) { whenDecision1(A1,A2,A3,A4); }
	}
	
	public static String Execute(Player_A A1,Player_A A2,Player_A A3,Player_A A4)
	{
		String canPlay="yes";
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Player A's turn: ");
		
		InputInt inputData=new InputInt();
		dice=0;
		while(dice==0)
		 {
		   dice=inputData.executeDice();
		 }
		
		if(dice==6)
		{ 	int decision=-1;
			InputInt inputInt=new InputInt();
			String name;
			
			
			if(A1.inGame==true && A2.inGame==true && A3.inGame==true && A4.inGame==true)
			{ 
				decision=0;
			}
			else if((A1.inGame==true && A1.hasFinished==false && (A1.index + dice <= 56))||(A2.inGame==true && A2.hasFinished==false && (A2.index + dice <= 56))|| (A3.inGame==true && A3.hasFinished==false && (A3.index + dice <= 56)) ||(A4.inGame==true && A4.hasFinished==false&& (A4.index + dice <= 56)))
			{
				System.out.println("Add A New Pound in the Game\n1=Yes\t0=No");
				while(decision==-1)
				{
						decision=inputInt.execute6();
				}
			}
			else decision=1;
			
			
			if(decision==1)
			{
				
				whenDecision1(A1,A2,A3,A4);
				
				
			}
			else if (decision==0)
			{
				 boolean hasInGame = A1.inGame || A2.inGame || A3.inGame || A4.inGame;
	                boolean hasMovable = false;

	                if (A1.inGame && movePlayer(A1, dice)) hasMovable = true;
	                if (A2.inGame && movePlayer(A2, dice)) hasMovable = true;
	                if (A3.inGame && movePlayer(A3, dice)) hasMovable = true;
	                if (A4.inGame && movePlayer(A4, dice)) hasMovable = true;

	                
	                    PoundMovement(A1, A2, A3, A4, dice);
	                

	                System.out.println(A2.x);
	                System.out.println(A2.y);
	           }
			
		}
		else
		{
			 boolean hasInGame = A1.inGame || A2.inGame || A3.inGame || A4.inGame;
	            boolean hasMovable = false;

	            if (A1.inGame && movePlayer(A1, dice)) hasMovable = true;
	            if (A2.inGame && movePlayer(A2, dice)) hasMovable = true;
	            if (A3.inGame && movePlayer(A3, dice)) hasMovable = true;
	            if (A4.inGame && movePlayer(A4, dice)) hasMovable = true;

	            if (!hasInGame) {
	                System.out.println("You don't have any pound in the game. Turn skipped.");
	            } else if (!hasMovable) {
	                System.out.println("No pound can move with this dice. Turn skipped.");
	            } else {
	                PoundMovement(A1, A2, A3, A4, dice);
	            }

	            System.out.println(A2.x);
	            System.out.println(A2.y);
		
	}
		if(A1.hasFinished && A2.hasFinished && A3.hasFinished && A4.hasFinished)
		{
			return "no";
		}
		else return "yes";
		}
	
	
	
	public static void main(String []args)
	{
		
//		
//		Player_A A1=new Player_A(2,11);
//		Player_A A2=new Player_A(5,11);
//		Player_A A3=new Player_A(2,14);
//		Player_A A4=new Player_A(5,14);
//		
//		System.out.println("Initialize x:"+A1.x);
//		System.out.println("Initialize y:"+A1.y);
//		
//	
	}

}
