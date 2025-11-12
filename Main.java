import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        Operation operation = new Operation();  //
        System.out.printf("Enter two numbers: ");
        int num1;
        int num2;
        num1=scanner.nextInt();
        num2=scanner.nextInt();
        System.out.printf("choose any of the following: ");
        System.out.printf("1.Addition = + \n");
        System.out.printf("2.Substraction = - \n");
        System.out.printf("3.Multiplication = * \n");
        System.out.printf("4.Division = / \n");
        System.out.printf("5.Exit\n");


        int choice;
        choice = scanner.nextInt();
        
            // while(choice != 5)
            // {
                switch (choice) {
                    case 1:
                    int a = operation.add(num1, num2);
                    System.out.printf("%d",a);
                        break;
                    case 2:
                    int s = operation.substract(num1, num2);
                    System.out.printf("%d" , s);
                    break;
        
                    case 3:
                    int m = operation.mul(num1, num2);
                    System.out.printf("%d" , m);
                    break;
                
                    case 4:
                    int d = operation.divide(num1, num2);
                    System.out.printf("%d" , d);
                    break;


                    case 5:
            System.out.println("Thank you for using the code");
            break;
            //}
          
            
        }
        scanner.close();
    }
}


        

    
    

