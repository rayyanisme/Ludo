package Ludo;


public class MovementPossible {
	
	public static  String[] IsPossible(Player_A A1,Player_A A2,Player_A A3,Player_A A4)
	{
		Player_A A=new Player_A();
		String[] possible = {null, "true", "true", "true", "true", "true", "true"};
		int dice;
		for(int i=1;i<=6;i++)
		{
			dice=i;
		if (A1.inGame && A.movePlayer(A1,dice)) {
			int x=A1.x;
			int y=A1.y;
			int index=A1.index;
	        for (int j = 0; j < dice; j++) 
	        {
	        
	            x += A1.path_x[index];
	            y += A1.path_y[index];
	            index++;
	        }
	        if(  ((x!=9&&y!=8))   &&((x==A2.x && y==A2.y) ||(x==A3.x && y==A3.y) ||(x==A3.x && y==A3.y)))
	        {
	        	possible[i]="false";
	        }
		}
	}
		
		return possible;
	}

}
