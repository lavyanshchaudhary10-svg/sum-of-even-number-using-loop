import java.util.*;
public class Main
{
	public static void main(String[] args) { 
	    System.out.print("Enter number = ");
	    Scanner cs = new Scanner(System.in);
	    int sum = 0;
	    int n = cs.nextInt();
	    for(int i =0; i<n; i++){
	        sum = sum+(2*n);
	    } 
	    System.out.print("sum of even number = ");
	    System.out.print(sum);
	    
	    }
	}
