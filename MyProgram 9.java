import java.util.Scanner;
public class MyProgram
{
    public static void main(String[] args)
    {
        Scanner keyedInput = new Scanner(System.in);
        
        int choice;
        int number;
        int power;
        int result;
        
        do
        {
            //create menu
            System.out.println("1. Square a number");
            System.out.println("2. Cube a number");
            System.out.println("3. Raise a number to any power");
            System.out.println("4. Exit");
            System.out.print("Enter your choice:");
            choice = keyedInput.nextInt();
            
            if (choice == 1)
            {
                //square a number
                System.out.print("Enter a number to square: ");
                number = keyedInput.nextInt();
                result = 1;
                
                for (int i = 1; i <= 2; i++)
                {
                    result = result * number;
                }
                
                    System.out.println("The square of " + number + " is " + result);
            }
            
            else if (choice == 2)
            //cube a number
            {
                System.out.print("Enter a number to cube: ");
                number = keyedInput.nextInt();
                result = 1;
                
                for (int i = 1; i <= 3; i++)
                {
                    result = result * number;
                }
                
                System.out.println("the cube of " + number + " is " + result);
            }
            
            else if (choice == 3)
            {
                //Raise to any power
                System.out.print("Enter the base number: ");
                number = keyedInput.nextInt();
                System.out.print("Enter the power: ");
                power = keyedInput.nextInt();
                
                result = 1;
                for (int i = 1; i <= power; i++)
                {
                    result = result * number;
                }
                
                System.out.println(number + " raised to the power of " + power + " is " + result);
            }
            
            else if (choice == 4)
            {
                //Exit
                System.out.println("Thanks BYE BYE");
            }
            else
            {
                System.out.println("Invalid choice. Enter a number between 1 and 4.");
            }
            
    } while (choice != 4);
    }    
}