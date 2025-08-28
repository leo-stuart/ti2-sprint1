import java.util.Scanner;

class Soma {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Algoritmo de Soma!");
        System.out.println("Digite um numero inteiro: ");
        int num1 = scan.nextInt();
        System.out.println("Digite outro numero inteiro: ");
        int num2 = scan.nextInt();
        System.out.print("Resultado: ");
        System.out.println(num1+num2);
        scan.close();

    }
    public static int soma(int num1, int num2){
        return num1 + num2;
    }
}