import java.util.*;
public class SpecificHandling {
    public static void main(String args[]){
        
        //array declaration
        int arr[] = new int[5];
        arr[0]=7;
        arr[1]=43;
        arr[2]=54;
        arr[3]=21;
        arr[4]=88;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array index: ");
        int ind= sc.nextInt();
        System.out.println("Enter the 2value you want to divide with: ");
        int number = sc.nextInt();
        try{
            System.out.println("The value at array index is: "+arr[ind]);
            System.out.println("the value of array value/number is: "+arr[ind]/number);
        }

        catch(ArithmeticException e){
            System.out.println("ArithmeticException occured.");
            System.out.println(e);
        }

        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundsException occured.");
            System.out.println(e);
        }

        catch(InputMismatchException e){
            System.out.println("InputMismatchException occured.");
            System.out.println(e);
        }

        catch(Exception e){
            System.out.println("Some other exception occured.");
            System.out.println(e);
        }
    }
}
