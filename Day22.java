import java.util.Scanner;

public class Day22 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        float X=sc.nextFloat();
        float Y=sc.nextFloat();

        float TotalRunrate=((X*10)+(Y*40))/50;

        System.out.printf("%.2f",TotalRunrate);
    }
    
}
