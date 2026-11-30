import java.util.Scanner;

public class SistemaGenetico {
    private static Paciente[] pacientes = new Paciente[100];
    private static int quantidade = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarPaciente();
                    break;
                case 2:
                    listarPacientes();
                    break;
                case 3:
                    pesquisarPorCodigo();
                    break;
                case 4:
                    pesquisarPorNome();
                    break;
                case 5:
                    alterarPaciente();
                    break;
                case 6:
                    removerPacienteMenu();
                    break;
                case 7:
                    contarBasesMenu();
                    break;
                case 8:
                    mostrarPercentuaisMenu();
                    break;
                case 9:
                    calcularPercentualGCMenu();
                    break;
                case 10:
                    compararDoisPacientesMenu();
                    break;
                case 11:
                    classificarSimilaridadeMenu();
                    break;
                case 12:
                    encontrarMaisSemelhanteMenu();
                    break;
                case 0:
                    System.out.println("Encerrando o Sistema de Perfis Genéticos...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=========================================");
        System.out.println("       SISTEMA DE PERFIS GENÉTICOS       ");
        System.out.println("                VERSÃO 2                 ");
        System.out.println("=========================================");
        System.out.println("1  - Cadastrar paciente");
        System.out.println("2  - Listar pacientes");
        System.out.println("3  - Pesquisar paciente por código");
        System.out.println("4  - Pesquisar paciente por nome");
        System.out.println("5  - Alterar paciente");
        System.out.println("6  - Remover paciente");
        System.out.println("------------ ANÁLISE GENÉTICA -----------");
        System.out.println("7  - Contar bases A, C, G e T");
        System.out.println("8  - Mostrar percentuais das bases");
        System.out.println("9  - Calcular percentual GC");
        System.out.println("10 - Comparar DNA de dois pacientes");
        System.out.println("11 - Classificar similaridade");
        System.out.println("12 - Encontrar paciente mais semelhante");
        System.out.println("-----------------------------------------");
        System.out.println("0  - Encerrar");
        System.out.println("=========================================");
    }

    //  MÉTODOS DE CRUD 

    public static void cadastrarPaciente() {
        if (quantidade >= pacientes.length) {
            System.out.println("Limite máximo de 100 pacientes atingido!");
            return;
        }

        int codigo = lerInteiro("Código do paciente: ");
        if (buscar(codigo) != null) {
            System.out.println("Erro: Já existe um paciente cadastrado com o código " + codigo + ".");
            return;
        }

        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();

        int idade = lerInteiro("Idade: ");

        System.out.print("Sexo (M/F): ");
        String sexo = scanner.nextLine().trim().toUpperCase();

        String dna;
        while (true) {
            System.out.print("Sequência de DNA (apenas A, C, G, T): ");
            dna = scanner.nextLine().trim().toUpperCase();
            if (AmostraDNA.isSequenciaValida(dna)) {
                break;
            }
            System.out.println("Sequência inválida! Informe apenas os caracteres A, C, G e T (não vazio).");
        }

        Paciente novo = new Paciente(codigo, nome, idade, sexo, dna);
        pacientes[quantidade] = novo;
        quantidade++;

        System.out.println("Paciente cadastrado com sucesso!");
    }

    // Polimorfismo
    public static void listarPacientes() {
        if (quantidade == 0) {
            System.out.println("Nenhum paciente cadastrado.");
            return;
        }

        System.out.println("\n--- LISTA DE PACIENTES CADASTRADOS ---");
        for (int i = 0; i < quantidade; i++) {
            Pessoa pessoaRef = pacientes[i]; // Upcasting para a classe abstrata Pessoa
            System.out.println("Tipo de Cadastro: " + pessoaRef.getTipoCadastro()); // Despacho dinâmico
            System.out.println(pessoaRef.toString()); // Executa o toString() sobrescrito em Paciente
            System.out.println("--------------------------------------");
        }
    }

    // Sobrecarga 1: buscar por código
    public static Paciente buscar(int codigo) {
        for (int i = 0; i < quantidade; i++) {
            if (pacientes[i].getCodigo() == codigo) {
                return pacientes[i];
            }
        }
        return null;
    }

    // Sobrecarga 2: buscar por nome
    public static Paciente buscar(String nome) {
        for (int i = 0; i < quantidade; i++) {
            if (pacientes[i].getNome().equalsIgnoreCase(nome.trim())) {
                return pacientes[i];
            }
        }
        return null;
    }

    private static void pesquisarPorCodigo() {
        int codigo = lerInteiro("Informe o código do paciente: ");
        Paciente p = buscar(codigo);
        if (p != null) {
            System.out.println("\nPaciente encontrado:\n" + p);
        } else {
            System.out.println("Paciente com código " + codigo + " não encontrado.");
        }
    }

    private static void pesquisarPorNome() {
        System.out.print("Informe o nome do paciente: ");
        String nome = scanner.nextLine();
        Paciente p = buscar(nome);
        if (p != null) {
            System.out.println("\nPaciente encontrado:\n" + p);
        } else {
            System.out.println("Paciente com nome \"" + nome + "\" não encontrado.");
        }
    }

    public static void alterarPaciente() {
        int codigo = lerInteiro("Informe o código do paciente a alterar: ");
        Paciente p = buscar(codigo);

        if (p == null) {
            System.out.println("Paciente não encontrado.");
            return;
        }

        System.out.println("Dados atuais:\n" + p);
        System.out.print("Novo nome (deixe vazio para manter '" + p.getNome() + "'): ");
        String novoNome = scanner.nextLine().trim();
        if (!novoNome.isEmpty()) {
            p.setNome(novoNome);
        }

        System.out.print("Nova idade (digite -1 para manter " + p.getIdade() + "): ");
        int novaIdade = lerInteiro("");
        if (novaIdade >= 0) {
            p.setIdade(novaIdade);
        }

        System.out.print("Novo sexo (deixe vazio para manter '" + p.getSexo() + "'): ");
        String novoSexo = scanner.nextLine().trim().toUpperCase();
        if (!novoSexo.isEmpty()) {
            p.setSexo(novoSexo);
        }

        while (true) {
            System.out.print("Nova sequência de DNA (deixe vazio para manter atual): ");
            String novoDna = scanner.nextLine().trim().toUpperCase();
            if (novoDna.isEmpty()) {
                break;
            }
            if (AmostraDNA.isSequenciaValida(novoDna)) {
                p.getAmostraDNA().setSequencia(novoDna);
                break;
            }
            System.out.println("Sequência inválida! Use apenas A, C, G e T.");
        }

        System.out.println("Dados do paciente atualizados com sucesso!");
    }

    public static boolean removerPaciente(int codigo) {
        int indice = -1;
        for (int i = 0; i < quantidade; i++) {
            if (pacientes[i].getCodigo() == codigo) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            return false;
        }

        // Deslocamento obrigatório para a esquerda no vetor
        for (int i = indice; i < quantidade - 1; i++) {
            pacientes[i] = pacientes[i + 1];
        }
        pacientes[quantidade - 1] = null;
        quantidade--;
        return true;
    }

    private static void removerPacienteMenu() {
        int codigo = lerInteiro("Informe o código do paciente a remover: ");
        if (removerPaciente(codigo)) {
            System.out.println("Paciente removido com sucesso!");
        } else {
            System.out.println("Paciente não encontrado.");
        }
    }

    // MÉTODOS DE ANÁLISE GENÉTICA 

    private static void contarBasesMenu() {
        Paciente p = selecionarPaciente("Informe o código do paciente: ");
        if (p == null) return;

        int[] bases = p.getAmostraDNA().contarTodasBases();
        System.out.println("\nContagem de bases para " + p.getNome() + " (DNA: " + p.getAmostraDNA().getSequencia() + "):");
        System.out.println("A = " + bases[0]);
        System.out.println("C = " + bases[1]);
        System.out.println("G = " + bases[2]);
        System.out.println("T = " + bases[3]);
    }

    private static void mostrarPercentuaisMenu() {
        Paciente p = selecionarPaciente("Informe o código do paciente: ");
        if (p == null) return;

        AmostraDNA dna = p.getAmostraDNA();
        System.out.println("\nComposição percentual para " + p.getNome() + " (DNA: " + dna.getSequencia() + "):");
        System.out.printf("A = %.2f%%\n", dna.percentualBase('A'));
        System.out.printf("C = %.2f%%\n", dna.percentualBase('C'));
        System.out.printf("G = %.2f%%\n", dna.percentualBase('G'));
        System.out.printf("T = %.2f%%\n", dna.percentualBase('T'));
    }

    private static void calcularPercentualGCMenu() {
        Paciente p = selecionarPaciente("Informe o código do paciente: ");
        if (p == null) return;

        AmostraDNA dna = p.getAmostraDNA();
        System.out.printf("\nPercentual combinado G+C de %s: %.2f%%\n", p.getNome(), dna.percentualGC());
    }

    private static void compararDoisPacientesMenu() {
        Paciente p1 = selecionarPaciente("Informe o código do primeiro paciente: ");
        if (p1 == null) return;

        Paciente p2 = selecionarPaciente("Informe o código do segundo paciente: ");
        if (p2 == null) return;

        double sim = ComparadorGenetico.calcularSimilaridade(p1.getAmostraDNA(), p2.getAmostraDNA());
        if (sim < 0) {
            System.out.println("Não é possível comparar: as sequências de DNA possuem comprimentos diferentes (" +
                               p1.getAmostraDNA().getSequencia().length() + " vs " +
                               p2.getAmostraDNA().getSequencia().length() + ").");
            return;
        }

        System.out.printf("\nSimilaridade entre %s e %s: %.2f%%\n", p1.getNome(), p2.getNome(), sim);
    }

    private static void classificarSimilaridadeMenu() {
        Paciente p1 = selecionarPaciente("Informe o código do primeiro paciente: ");
        if (p1 == null) return;

        Paciente p2 = selecionarPaciente("Informe o código do segundo paciente: ");
        if (p2 == null) return;

        double sim = ComparadorGenetico.calcularSimilaridade(p1.getAmostraDNA(), p2.getAmostraDNA());
        if (sim < 0) {
            System.out.println("Não é possível classificar: as sequências de DNA possuem comprimentos diferentes.");
            return;
        }

        String classificacao = ComparadorGenetico.classificar(sim);
        System.out.printf("\nSimilaridade: %.2f%% -> Classificação: %s\n", sim, classificacao);
    }

    private static void encontrarMaisSemelhanteMenu() {
        Paciente referencia = selecionarPaciente("Informe o código do paciente de referência: ");
        if (referencia == null) return;

        Paciente maisSemelhante = ComparadorGenetico.encontrarMaisSemelhante(referencia, pacientes, quantidade);

        if (maisSemelhante == null) {
            System.out.println("Não foi encontrado outro paciente com sequência de DNA de mesmo comprimento para comparação.");
            return;
        }

        double sim = ComparadorGenetico.calcularSimilaridade(
                referencia.getAmostraDNA(),
                maisSemelhante.getAmostraDNA()
        );

        System.out.println("\nPaciente de referência:");
        System.out.println("Código: " + referencia.getCodigo() + " | Nome: " + referencia.getNome());
        System.out.println("Paciente com maior similaridade:");
        System.out.println("Código: " + maisSemelhante.getCodigo() + " | Nome: " + maisSemelhante.getNome());
        System.out.printf("Similaridade: %.2f%% (%s)\n", sim, ComparadorGenetico.classificar(sim));
    }

    // MÉTODOS AUXILIARES 

    private static Paciente selecionarPaciente(String mensagem) {
        int codigo = lerInteiro(mensagem);
        Paciente p = buscar(codigo);
        if (p == null) {
            System.out.println("Paciente com código " + codigo + " não encontrado.");
        }
        return p;
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            if (!mensagem.isEmpty()) {
                System.out.print(mensagem);
            }
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Digite um número inteiro: ");
            }
        }
    }
}
      

