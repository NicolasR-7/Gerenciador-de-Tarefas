import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

class Usuario {

    String nome;
    String login;
    String senha;

    public Usuario(String nome, String login, String senha) {

        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }
}

class Tarefas {

    String tarefa;
    boolean concluida;

    public Tarefas(String tarefa){

        this.tarefa = tarefa;
        this.concluida = false;
    }
}

public class GerenciadordeTarfeas {

    static ArrayList<Usuario> ListaUsuarios = new ArrayList<Usuario>();
    static ArrayList<Tarefas> ListaTarefas = new ArrayList<Tarefas>();
    static Scanner input = new Scanner(System.in);
    static Usuario usuarioLogado = null;
    static int limitetentativa = 3;
    static int tentativas = 0;

    public static void main(String []args) {
        boolean sistema = true;

        while(sistema) {
            
            System.out.println("╔═══════════════════════════╗");
            System.out.println("║     PAINEL GERENCIADOR    ║");
            System.out.println("╚═══════════════════════════╝");
            System.out.println("[1] - [Criar Conta]");
            System.out.println("[2] - [Fazer login]");
            System.out.println("[3] - [Fechar Gerenciador]");
            System.out.println("Escolher: ");

            int opcaoPainel = 0;

            try {
                opcaoPainel = input.nextInt();
                input.nextLine();

                if (opcaoPainel == 1) {
                    criarConta();

                } else if (opcaoPainel == 2) {
                    int opcaofazerLogin = fazerLogin();

                    if(opcaofazerLogin == 1) {
                        System.out.println("Acesso realizado com sucesso!");
                        menuLogado();

                    } else if (opcaofazerLogin == 0) {
                        System.out.printf("\nAcesso não encontrado!. Restam %s\n", (limitetentativa - tentativas));
                        continue;

                    } else if (opcaofazerLogin == 2){
                        System.out.println("Limite de tentativas atingido!, Acesso bloqueado.");
                        break;
                    }

                } else if (opcaoPainel == 3) {
                    System.out.println("Gerenciador Fechado.");
                    break;

                } else {
                    System.out.printf("\nEscolha um N° Valido Neguin!. Tás a ver %d na lista?\n", opcaoPainel);
                    continue;
                }
            } catch (InputMismatchException e) {
                System.out.println("Selecione um N° não uma Letra!");
                input.nextLine();
                continue;
            }
        }
    }

    public static void criarConta() {
        boolean contaIgual = false;

        System.out.println("╔═══════════════════════════╗");
        System.out.println("║        CRIAR CONTA        ║");
        System.out.println("╚═══════════════════════════╝");

        System.out.println("Crie um nome: ");
        String nomeCriado = input.nextLine();

        System.out.println("Criar Login: ");
        String loginCriado = input.nextLine();

        System.out.println("Criar Senha: ");
        String senhaCriada = input.nextLine();

        if (nomeCriado.isEmpty() || loginCriado.isEmpty() || senhaCriada.isEmpty()) {
            System.out.println("Campos de Preenchimento Vazio. Preencha-os!");
            return;
        }

        for (Usuario usuario : ListaUsuarios) {
            if (loginCriado.equals(usuario.login)) {
                contaIgual = true;
                break;
            }
        }

        if (contaIgual) {
            System.out.println("Este login já existe neguin!");
            return;
        }

        Usuario novoUsuario = new Usuario(nomeCriado, loginCriado, senhaCriada);
        ListaUsuarios.add(novoUsuario);

        System.out.println("Conta criada com êxito.\n");

    }

    public static int fazerLogin() {

        System.out.println("╔══════════════════════════╗");
        System.out.println("║       FAZER LOGIN        ║");
        System.out.println("╚══════════════════════════╝");

        System.out.println("Digite seu Login: ");
        String loginDigitado = input.nextLine();

        System.out.println("Digite sua Senha: ");
        String senhaDigitada = input.nextLine();

        boolean encontrado = false;

        for (Usuario novoUsuario : ListaUsuarios) {
            if (loginDigitado.equals(novoUsuario.login) && senhaDigitada.equals(novoUsuario.senha)) {
                usuarioLogado = novoUsuario;
                encontrado = true;
                tentativas = 0;
                break;
            }
        }

        if (!encontrado) {
            tentativas++;

            if (tentativas >= limitetentativa) {
                return 2;

            }
            return 0;

        }
        return 1;

    }

    public static void menuLogado() {
        while (usuarioLogado != null){

            System.out.println("╔══════════════════════════╗");
            System.out.println("║  GERENCIADOR DE TAREFAS  ║");
            System.out.println("╚══════════════════════════╝");

            System.out.println("[1] [Adicionar tarefa]");
            System.out.println("[2] [Listar tarefas]");
            System.out.println("[3] [Concluir tarefa]");
            System.out.println("[4] [Remover tarefa]");
            System.out.println("[5] [Sair]");
            System.out.print("Escolha uma opcao: ");

            int opcaoLogado = 0;

            try {
                opcaoLogado = input.nextInt();
                input.nextLine();

                if(opcaoLogado == 1) {
                    adicionarTarefa();

                } else if (opcaoLogado == 2) {
                    listarTarefas();

                } else if (opcaoLogado == 3){
                    concluirTarefa();

                } else if(opcaoLogado == 4){
                    removerTarefa();

                } else if (opcaoLogado == 5){
                    usuarioLogado = null;

                } else {
                    System.out.printf("\nEscolha um N° Valido Neguin!. Tás a ver %d na lista?\n", opcaoLogado);
                    continue;
                }

            } catch (InputMismatchException e) {
                System.out.println("Selecione um N° não uma Letra!");
                input.nextLine();
                continue;
            }
        }
    }

    public static void adicionarTarefa() {
        boolean tarefaigual = false;

        System.out.println("╔═════════════════════════╗");
        System.out.println("║    ADICIONAR TAREFAS    ║");
        System.out.println("╚═════════════════════════╝");

        System.out.println("Adicione uma tarefa: ");
        String tarefaAdicionada = input.nextLine();

        if (tarefaAdicionada.isEmpty()) {
            System.out.println("Campo de tarefa vazio!.");
            return;

        }

        for (Tarefas tarefas : ListaTarefas) {
            if (tarefaAdicionada.equals(tarefas.tarefa)) {
                tarefaigual = true;
                break;
            }
        }

        if (tarefaigual) {
            System.out.println("Essa tarefa já existe");
            return;
        }

        Tarefas novaTarefas = new Tarefas(tarefaAdicionada);
        ListaTarefas.add(novaTarefas);
        
    }

    public static void listarTarefas() {

        System.out.println("╔═════════════════════════╗");
        System.out.println("║     LISTAR TAREFAS      ║");
        System.out.println("╚═════════════════════════╝");
        
        System.out.println("[SUAS TAREFAS]");

        if (ListaTarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");

        } else {

            for (Tarefas t : ListaTarefas) {
            String status = t.concluida ? "[X]" : "[ ]";
            System.out.println(status + " " + t.tarefa);
}

        }

        System.out.println("\n[1] - [Voltar]");
        int opcaoListartarefa = 0;

        try {
            opcaoListartarefa = input.nextInt();
            input.nextLine();
            if (opcaoListartarefa == 1) {
                return;
            } else {
                System.out.printf("\nEscolha um N° Valido Neguin!. Tás a ver %d ?\n", opcaoListartarefa);
            }
        } catch (InputMismatchException e) {
            System.out.println("Selecione um N° não uma Letra!");
            input.nextLine();
        }
    }

    public static void concluirTarefa() {  //Esse metódo eu não peguei ainda!!

        System.out.println("╔═════════════════════════╗");
        System.out.println("║    CONCLUIR TAREFA      ║");
        System.out.println("╚═════════════════════════╝");

        if (ListaTarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada para concluir.");
            return;
        }

        for (int i = 0; i < ListaTarefas.size(); i++) {
            Tarefas t = ListaTarefas.get(i);
            String status = t.concluida ? "[X]" : "[ ]";
            System.out.println("[" + (i + 1) + "] " + status + " " + t.tarefa);
        }

        System.out.print("\nDigite o número da tarefa concluída (ou 0 para voltar): ");
        try {
            int escolha = input.nextInt();
            input.nextLine();

            if (escolha == 0) {
                return;
            }

            if (escolha > 0 && escolha <= ListaTarefas.size()) {
                Tarefas tarefaSelecionada = ListaTarefas.get(escolha - 1);
            
                if (tarefaSelecionada.concluida) {
                    System.out.println("Essa tarefa já está concluída!");
                } else {
                    tarefaSelecionada.concluida = true;
                    System.out.println("Tarefa '" + tarefaSelecionada.tarefa + "' concluída!");
                }
            } else {
                System.out.printf("\nEscolha um N° Valido Neguin!. Tás a ver %d na lista?\n", escolha);
            }
        } catch (InputMismatchException e) {
            System.out.println("Selecione um N° não uma Letra!");
            input.nextLine();
        }
    }

    public static void removerTarefa() {  //Esse metódo eu não peguei ainda!!

        System.out.println("╔═════════════════════════╗");
        System.out.println("║     REMOVER TAREFA      ║");
        System.out.println("╚═════════════════════════╝");

        if (ListaTarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada para remover.");
            return;
        }

        for (int i = 0; i < ListaTarefas.size(); i++) {
            Tarefas t = ListaTarefas.get(i);
            String status = t.concluida ? "[X]" : "[ ]";
            System.out.println("[" + (i + 1) + "] " + status + " " + t.tarefa);
        }

        System.out.print("\nDigite o número da tarefa para remover (ou 0 para voltar): ");
        
        try {
            int escolha = input.nextInt();
            input.nextLine();

            if (escolha == 0) {
                return;
            }

            if (escolha > 0 && escolha <= ListaTarefas.size()) {
                Tarefas tarefaRemovida = ListaTarefas.remove(escolha - 1);
                System.out.println("Tarefa '" + tarefaRemovida.tarefa + "' removida com sucesso!");
            } else {
                System.out.printf("\nEscolha um N° Valido Neguin!. Tás a ver %d na lista?\n", escolha);
            }
        } catch (InputMismatchException e) {
            System.out.println("Selecione um N° não uma Letra!");
            input.nextLine();
        }
    }

}