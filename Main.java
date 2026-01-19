import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Ingresso meuIngresso =  null;

        System.out.println("=====Cinema=====");
        System.out.println("Bem-Vindo !");
        System.out.println("Que filme deseja ver? ");
        String nome = sc.next();

        System.out.println("Escolha o tipo de ingresso: ");
        System.out.println("[1] Ingresso Normal, [2] Ingresso Vip ");
        int opcao = sc.nextInt();


        // 2. POLIMORFISMO: A mesma variável assume formas diferentes
        if(opcao == 1 ){

            meuIngresso = new IngressoNormal(nome, 20.0);
        }else {

            meuIngresso = new IngressosVip(nome, 20.0);
        }

        //Executando mensagem dos Ingresss Vip e Normal

        System.out.println("\n--- DETALHES DA COMPRA ---");

        meuIngresso.imprimirTipo();

        System.out.println("Preço Final: R$ " + meuIngresso.getPreco());

        sc.close();
        
    }
}