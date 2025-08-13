import java.util.Scanner;
public class ContaTerminal{
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Por favor, digite o número da Conta !");
        int numero = scanner.nextInt();
        scanner.nextLine(); // limpa o buffer
        System.out.println("Por favor, digite a Agência !");
        String Agencia = scanner.nextLine();
        System.out.println("Por favor, digite o seu nome !");
        String Nome = scanner.nextLine();
        System.out.println("Por favor, digite o saldo !");
        float saldo = scanner.nextFloat();
        System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %d e seu saldo %.2f já está disponível para saque", Nome,Agencia,numero,saldo);
    }

 
}
