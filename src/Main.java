import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Encontre o plano cartesiano");

        double X = sc.nextDouble();
        double Y = sc.nextDouble();

        if (X >  0 && Y > 0){
            System.out.println("Q1 - Primeiro quadrante");
        } else if (X < 0 && Y > 0){
            System.out.println("Q2 - Segundo quadrante");
        } else if (X < 0 && Y < 0) {
            System.out.println("Q3 - Terceiro quadrante");
        } else if (X > 0 && Y < 0) {
            System.out.println("Q4 - Quarto quadrante");
        } else {
            System.out.println("Origem");
        }


    }
}