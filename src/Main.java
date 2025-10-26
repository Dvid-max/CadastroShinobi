import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        Cadastro   cadastro = new Cadastro();
        short resposta = -1;
        do {

            System.out.println("\nDigite '1' para cadastrar ninja: ");
            System.out.println("Digite '2' para remover ninja: ");
            System.out.println("Digite '3' para listar ninjas: ");
            System.out.println("Digite '4' para selecionar por indice: ");
            System.out.println("Digite '5' para adicionar ninja no início: ");
            System.out.println("Digite '0' para sair:  ");

            resposta = sc.nextShort();

            switch (resposta) {
                case 1:
                    System.out.println("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Nome: ");
                    String nome = sc.nextLine();
                    System.out.println("Vila: ");
                    String vila = sc.nextLine();

                    Ninja  ninja = new Ninja(idade, nome, vila);
                    cadastro.cadastrarObjeto(ninja);
                    break;
                case 2:
                    System.out.println("REMOVER NINJA");
                    System.out.println("Número do índice: ");
                    int numero = sc.nextInt();
                    cadastro.removerPorIndice(numero);
                    System.out.println("Ninja removido com sucesso!");
                    break;
                case 3:
                    System.out.println("LISTA DE NINJAS");
                    cadastro.listarObjeto();
                    break;
                case 4:
                    System.out.println("SELECIONAR POR INDICE");
                    System.out.println("Número do indice: ");
                    numero = sc.nextInt();
                    cadastro.acessarPorIndice(numero);
                    break;
                case 5:
                    System.out.println("ADICIONAR NINJA NO INICIO");
                    System.out.println("Idade: ");
                    int idade2 = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Nome: ");
                    String nome2 = sc.nextLine();
                    System.out.println("Vila: ");
                    String vila2 = sc.nextLine();

                    Ninja  ninja2 = new Ninja(idade2, nome2, vila2);
                    cadastro.adicionarNoInicio(ninja2);
                    break;
            }

        }while (resposta != 0);

        System.out.println("Programa finalizado...");

    }
}
