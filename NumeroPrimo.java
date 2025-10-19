import java.util.Scanner;
public class NumeroPrimo {
    public static boolean TestedeNumPrimo(int numero){
        if (numero <= 1){
            return false;
        }
        if (numero <= 3){
            return true;
        }
        if (numero % 2 == 0 || numero % 3 == 0) return false;

        int i = 5;
        while (i * i <= numero){
            /* Essa linha de código inicia um loop que continua enquanto o quadrado
               de i for menor ou igual ao número que está sendo testado */
            if (numero % i == 0 || numero % (i + 2) == 0) return false;
            i += 6;
            /* A forma 6k + 1 afirma que todo número maior que 3 pode ser expresso
               na forma 6k + 1, onde o k é um número inteiro */
        }
        return true;
    }
    public static void main(String [] args){
        Scanner primo = new Scanner (System.in);
        System.out.print("Digite um número inteiro para verificar se é um primo: ");
        int numero = primo.nextInt();
        if (TestedeNumPrimo(numero)){
            System.out.print("O número "+ numero +" é um número primo");
        }
            else{
            System.out.print("O número "+ numero +" não é um número primo");
        }
            primo.close();       
    }
    
}
