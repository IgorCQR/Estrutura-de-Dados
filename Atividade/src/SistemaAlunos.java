import java.util.Scanner;

public class SistemaAlunos {
    private static Aluno[] listaAlunos;
    private static int totalAlunos = 0;
    private static Scanner leitor = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Quantos alunos deseja cadastrar? ");
        int tamanho = leitor.nextInt();
        listaAlunos = new Aluno[tamanho];

        int opcao;
        do {
            exibirMenu();
            opcao = leitor.nextInt();

            switch (opcao) {
                case 1: cadastrar(); break;
                case 2: relatorioNomeCrescente(); break;
                case 3: relatorioRADecrescente(); break;
                case 4: relatorioAprovadosNome(); break;
                case 5: System.out.println("Finalizando..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 5);
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU DE OPÇÕES ---");
        System.out.println("1. Cadastrar Alunos");
        System.out.println("2. Relatório por Nome (A-Z)");
        System.out.println("3. Relatório por RA (Decrescente)");
        System.out.println("4. Relatório de Aprovados (Nome A-Z)");
        System.out.println("5. Encerrar");
        System.out.print("Escolha: ");
    }

    private static void cadastrar() {
        if (totalAlunos < listaAlunos.length) {
            System.out.print("Nome: "); String nome = leitor.nextLine();
            System.out.print("RA: "); int ra = leitor.nextInt();
            System.out.print("Idade: "); int idade = leitor.nextInt();
            leitor.nextLine();
            System.out.print("Sexo: "); String sexo = leitor.nextLine();
            System.out.print("Média: "); double media = leitor.nextDouble();

            listaAlunos[totalAlunos] = new Aluno(nome, ra, idade, sexo, media);
            totalAlunos++;
            System.out.println("Aluno cadastrado com sucesso!");
        } else {
            System.out.println("Limite de cadastros atingido!");
        }
    }

    // Bubble Sort por Nome (Crescente)
    private static void relatorioNomeCrescente() {
        for (int i = 0; i < totalAlunos - 1; i++) {
            for (int j = 0; j < totalAlunos - 1 - i; j++) {
                if (listaAlunos[j].getNome().compareToIgnoreCase(listaAlunos[j+1].getNome()) > 0) {
                    Aluno temp = listaAlunos[j];
                    listaAlunos[j] = listaAlunos[j+1];
                    listaAlunos[j+1] = temp;
                }
            }
        }
        imprimirLista(listaAlunos, totalAlunos);
    }

    // Selection Sort por RA (Decrescente)
    private static void relatorioRADecrescente() {
        for (int i = 0; i < totalAlunos - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < totalAlunos; j++) {
                if (listaAlunos[j].getRa() > listaAlunos[maxIdx].getRa()) {
                    maxIdx = j;
                }
            }
            Aluno temp = listaAlunos[maxIdx];
            listaAlunos[maxIdx] = listaAlunos[i];
            listaAlunos[i] = temp;
        }
        imprimirLista(listaAlunos, totalAlunos);
    }

    private static void relatorioAprovadosNome() {
        relatorioNomeCrescente(); // recicla a ordenação por nome
        System.out.println("\n--- LISTA DE APROVADOS ---");
        for (int i = 0; i < totalAlunos; i++) {
            if (listaAlunos[i].getResultado().equals("Aprovado")) {
                System.out.println(listaAlunos[i]);
            }
        }
    }

    private static void imprimirLista(Aluno[] lista, int n) {
        for (int i = 0; i < n; i++) {
            System.out.println(lista[i]);
        }
    }
}