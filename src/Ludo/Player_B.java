package Ludo;
import java.util.*;
import Player.InputInt;

public class Player_B {
	int x;
	int y;
	int  index;
	boolean inGame;
	boolean canMovePound;
	static int dice=0;
	boolean hasFinished;
	int[] path_x;
	int[] path_y;
	
	static int[]path_B_X= {1,1,1,1,1,0,0,0,0,0,2,2,0,0,0,0,0,1,1,1,1,1,1,0,0,-1,-1,-1,-1,-1,-1,0,0,0,0,0,-2,-2,0,0,0,0,0,-1,-1,-1,-1,-1,-1,0,1,1,1,1,1,3};
	static int[] path_B_Y= {0,0,0,0,-1,-1,-1,-1,-1,-1,0,0,1,1,1,1,1,1,0,0,0,0,0,1,1,0,0,0,0,0,1,1,1,1,1,1,0,0,-1,-1,-1,-1,-1,-1,0,0,0,0,0,-1,0,0,0,0,0,0};
	
	Player_B()
	{
		
	}
	
	Player_B(int x,int y)
	{
		this.x=x;
		this.y=y;
		this.index = 0;
	    this.inGame = false;
	    this.canMovePound=false;
	    this.hasFinished=false;	    
	    this.path_x=path_B_X;
	    this.path_y=path_B_Y;	    	
	}
	
	public static void FinishGame(Player_B player)
	{
		if (player.x==9 && player.y==8) player.hasFinished=true;
	}
	
	public static String choosePoundWheninGame(Player_B B1,Player_B B2,Player_B B3,Player_B B4,int dice)
	{
		Scanner sc=new Scanner(System.in);
		int choice;
		boolean canMove = false;
		
		  if (B1.inGame && movePlayer(B1, dice) && !B1.hasFinished) canMove = true;
		  if (B2.inGame && movePlayer(B2, dice) && !B2.hasFinished) canMove = true;
		  if (B3.inGame && movePlayer(B3, dice) && !B3.hasFinished) canMove = true;
		  if (B4.inGame && movePlayer(B4, dice) && !B4.hasFinished) canMove = true;
		  if (!canMove) return null;
		  
		  
		System.out.println("Choose which Pound to Move");
		if(B1.inGame==true && movePlayer(B1,dice) && B1.hasFinished!=true)
		{
			System.out.print("B1 : 1\t");
		}
		if(B2.inGame==true && movePlayer(B2,dice) && B2.hasFinished!=true)
		{
			System.out.print("B2 : 2\t");
		}
		if(B3.inGame==true && movePlayer(B3,dice) && B3.hasFinished!=true)
		{
			System.out.print("B3 : 3\t");
		}
		if(B4.inGame==true && movePlayer(B4,dice) && B4.hasFinished!=true)
		{
			System.out.print("B4 : 4\n");
		}
		System.out.println("Choice: ");
		choice=sc.nextInt();
		
		if (choice == 1 && B1.inGame && B1.canMovePound) return "B1";
		else if (choice == 2 && B2.inGame && B2.canMovePound) return "B2";
		else if (choice == 3 && B3.inGame && B3.canMovePound) return "B3";
		else if (choice == 4 && B4.inGame && B4.canMovePound) return "B4";
		else {
		    System.out.println("Invalid or immovable pound selected. Try again.");
		    return choosePoundWheninGame(B1, B2, B3, B4, dice);
		}
		
	}
	
	public static boolean movePlayer(Player_B player,int dice)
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
	
	public static boolean playerMovement(Player_B player, int dice) {
	    if (player.inGame && movePlayer(player,dice)) {
	        for (int i = 0; i < dice; i++) {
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
	
	public static void PoundMovement(Player_B B1,Player_B B2,Player_B B3,Player_B B4,int dice)
	{
		
		boolean moved = false;

	    while (!moved) {
	        String name = choosePoundWheninGame(B1, B2, B3, B4,dice);
	        if(name==null)
	        {
	        	System.out.println("No Movement possible, Turned Skipped");
	        	break;
	        }

	        switch (name) {
	            case "B1": moved = playerMovement(B1, dice); FinishGame(B1); break;
	            case "B2": moved = playerMovement(B2, dice); FinishGame(B2);break;
	            case "B3": moved = playerMovement(B3, dice); FinishGame(B3);break;
	            case "B4": moved = playerMovement(B4, dice); FinishGame(B4);break;
	            default:
	                System.out.println("Invalid selection. Try again.");
	        }

	        if (!moved) {
	            System.out.println("Please select another valid pound.");
	        }
	    }

	}
	
	
	static public String choosePoundWhenNotinGame(Player_B B1,Player_B B2,Player_B B3,Player_B B4)
	{
		InputInt inputInt=new InputInt();
		int choice=0;
		String name;
		System.out.println("Choose which Pound to take in Game");
		

		
		if(B1.inGame==false)
		{
			System.out.print("B1 : 1\t");
		}
		if(B2.inGame==false)
		{
			System.out.print("B2 : 2\t");
		}
		if(B3.inGame==false)
		{
			System.out.print("B3 : 3\t");
		}
		if(B4.inGame==false)
		{
			System.out.print("B4 : 4\n");
		}
		
		while(choice==0)
		{
		choice=inputInt.executeChoice();
		}
		if(choice==1 && B1.inGame==false) return "B1";
		else if(choice==2 && B2.inGame==false) return "B2";
		else if(choice==3 && B3.inGame==false) return "B3";
		else  if(choice==4 && B4.inGame==false)   return "B4";
		else {System.out.println("Pound Already in Game,Please Choose Another Pound");
		return "Repeat Choice";}
		
	}
	
	public static void whenDecision1(Player_B B1,Player_B B2,Player_B B3,Player_B B4)
	{
		 String name=choosePoundWhenNotinGame(B1,B2,B3,B4);
		
		if(name==null)
		{
			System.out.println("No pound Available to enter.Turn Skipped");
			return;
		}
		if(name.equals("B1")) {B1.inGame=true;B1.x=2;B1.y=7;}
		
		else if(name.equals("B2")) {B2.inGame=true;B2.x=2;B2.y=7;}
		
		else if(name.equals("B3")) {B3.inGame=true;B3.x=2;B3.y=7;}
		
		else if(name.equals("B4")) {B4.inGame=true;B4.x=2;B4.y=7;}
		else if(name.equals("Repeat Choice")) { whenDecision1(B1,B2,B3,B4); }
	}
	
	public static String Execute(Player_B B1,Player_B B2,Player_B B3,Player_B B4)
	{
		System.out.println("Player B's turn: ");
		String canPlay="yes";
		Scanner scan=new Scanner(System.in);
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
			
			
			if(B1.inGame==true && B2.inGame==true && B3.inGame==true && B4.inGame==true)
			{ 
				decision=0;
			}
			else if((B1.inGame==true && B1.hasFinished==false && (B1.index + dice <= 56))||(B2.inGame==true && B2.hasFinished==false && (B2.index + dice <= 56))|| (B3.inGame==true && B3.hasFinished==false && (B3.index + dice <= 56)) ||(B4.inGame==true && B4.hasFinished==false&& (B4.index + dice <= 56)))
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
				
				whenDecision1(B1,B2,B3,B4);
				
				
			}
			else if (decision==0)
			{
				 boolean hasInGame = B1.inGame || B2.inGame || B3.inGame || B4.inGame;
	                boolean hasMovable = false;

	                if (B1.inGame && movePlayer(B1, dice)) hasMovable = true;
	                if (B2.inGame && movePlayer(B2, dice)) hasMovable = true;
	                if (B3.inGame && movePlayer(B3, dice)) hasMovable = true;
	                if (B4.inGame && movePlayer(B4, dice)) hasMovable = true;

	                
	                    PoundMovement(B1, B2, B3, B4, dice);
	                

	                System.out.println(B2.x);
	                System.out.println(B2.y);
	           }
			
		}
		else
		{
			 boolean hasInGame = B1.inGame || B2.inGame || B3.inGame || B4.inGame;
	            boolean hasMovable = false;

	            if (B1.inGame && movePlayer(B1, dice)) hasMovable = true;
	            if (B2.inGame && movePlayer(B2, dice)) hasMovable = true;
	            if (B3.inGame && movePlayer(B3, dice)) hasMovable = true;
	            if (B4.inGame && movePlayer(B4, dice)) hasMovable = true;

	            if (!hasInGame) {
	                System.out.println("You don't have any pound in the game. Turn skipped.");
	            } else if (!hasMovable) {
	                System.out.println("No pound can move with this dice. Turn skipped.");
	            } else {
	                PoundMovement(B1, B2, B3, B4, dice);
	            }

	            System.out.println(B2.x);
	            System.out.println(B2.y);
		
	}
		if(B1.hasFinished && B2.hasFinished && B3.hasFinished && B4.hasFinished)
		{
			return "no";
		}
		else return "yes";
		}
	
	
	
	public static void main(String []args)
	{
		
//		
//		Player_B B1=new Player_B(2,11);
//		Player_B B2=new Player_B(5,11);
//		Player_B B3=new Player_B(2,14);
//		Player_B B4=new Player_B(5,14);
//		
//		System.out.println("Initialize x:"+B1.x);
//		System.out.println("Initialize y:"+B1.y);
//		
//	
	}


}
