package game;

import java.util.Random;
import java.util.Scanner;

public class Program
{
	static int enemyPoint = 0;
	static int myPoint = 0;
	
	public static void main(String[] args) 
	{
		Random random = new Random();
		Scanner scanner = new Scanner(System.in);
		
		String moves[] = {"scissors", "paper", "rock"};
		
		while(true)
		{
			String enemyMove = moves[random.nextInt(3)].toLowerCase();
			
			System.out.print("\nMove: ");
			String move = scanner.next().toLowerCase();
		
			System.out.printf("Enemy move: %s",enemyMove);
			if(move.equals(enemyMove))
				System.out.println("\nTie!");
			else if (move.equals("scissors") && enemyMove.equals("paper"))
			{
				System.out.println();
				myPoint++;
			}
			else if (move.equals("scissors") && enemyMove.equals("rock"))
			{
				System.out.println();
				enemyPoint++;
			}
			else if (move.equals("paper") && enemyMove.equals("scissors"))
			{
				System.out.println();
				enemyPoint++;
			}
			else if (move.equals("paper") && enemyMove.equals("rock"))
			{
				System.out.println();
				myPoint++;
			}
			else if (move.equals("rock") && enemyMove.equals("scissors"))
			{
				System.out.println();
				myPoint++;
			}
			else if (move.equals("rock") && enemyMove.equals("paper"))
			{
				System.out.println();
				enemyPoint++;
			}
			else if (move.equals("q"))
			{
				break;
			}
			else
			{
				System.out.println("\nInvalid move!");
			}
			showPoint();
		}
		System.out.println("\n<- Result ->\n");
		
		showPoint();
		
		if(myPoint > enemyPoint)
		{
			System.out.println("\nYou have won!");
		}
		else if (enemyPoint > myPoint)
		{
			System.out.println("\nThe computer has won!");
		}
		else
		{
			System.out.println("\nTie!");
		}
		
		scanner.close();
	
	}
	public static void showPoint()
	{
		System.out.printf("My point: %d\nEnemy point: %d",myPoint, enemyPoint);
	}
}
