import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

// Classe Usuario
class Usuario {
    private String nome;
    private String email;
    private String telefone;

    public Usuario(String nome, String email, String telefone) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return nome + " (" + email + ", " + telefone + ")";
    }
}

// Classe Evento
class Evento {
    private String nome;
    private String categoria;
    private LocalDateTime dataHora;
    private String descricao;
    private List<Usuario> participantes = new ArrayList<>();

    public Evento(String nome, String categoria, LocalDateTime dataHora, String descricao) {
        this.nome = nome;
        this.categoria = categoria;
        this.dataHora = dataHora;
        this.descricao = descricao;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getNome() {
        return nome;
    }

    public void adicionarParticipante(Usuario u) {
        participantes.add(u);
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return nome + " | " + categoria + " | " + dataHora.format(fmt) + " | " + descricao +
               "\nParticipantes: " + participantes.size();
    }
}

// Classe SistemaEventos
class SistemaEventos {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Evento> eventos = new ArrayList<>();

    // Cadastrar usuário
    public void cadastrarUsuario(String nome, String email, String telefone) {
        usuarios.add(new Usuario(nome, email, telefone));
        System.out.println("Usuário cadastrado com sucesso!");
    }

    // Cadastrar evento
    public void cadastrarEvento(String nome, String categoria, LocalDateTime dataHora, String descricao) {
        eventos.add(new Evento(nome, categoria, dataHora, descricao));
        System.out.println("Evento cadastrado com sucesso!");
    }

    // Listar eventos ordenados por data
    public void listarEventos() {
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }
        eventos.stream()
               .sorted(Comparator.comparing(Evento::getDataHora))
               .forEach(System.out::println);
    }

    // Confirmar presença
    public void confirmarPresenca(String nomeEvento, Usuario usuario) {
        for (Evento e : eventos) {
            if (e.getNome().equalsIgnoreCase(nomeEvento)) {
                e.adicionarParticipante(usuario);
                System.out.println("Presença confirmada no evento: " + nomeEvento);
                return;
            }
        }
        System.out.println("Evento não encontrado!");
    }

    // Salvar eventos em arquivo
    public void salvarEventos(String nomeArquivo) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeArquivo))) {
            for (Evento e : eventos) {
                bw.write(e.toString());
                bw.newLine();
            }
            System.out.println("Eventos salvos em arquivo.");
        } catch (IOException ex) {
            System.out.println("Erro ao salvar arquivo: " + ex.getMessage());
        }
    }
}

// Classe principal com menu
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaEventos sistema = new SistemaEventos();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Cadastrar Evento");
            System.out.println("3 - Listar Eventos");
            System.out.println("4 - Confirmar Presença");
            System.out.println("5 - Salvar em Arquivo");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();
            sc.nextLine(); // consumir quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    sistema.cadastrarUsuario(nome, email, telefone);
                    break;

                case 2:
                    System.out.print("Nome do evento: ");
                    String nomeEvento = sc.nextLine();
                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();
                    System.out.print("Data e hora (dd/MM/yyyy HH:mm): ");
                    String dataStr = sc.nextLine();
                    LocalDateTime dataHora = LocalDateTime.parse(dataStr, fmt);
                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();
                    sistema.cadastrarEvento(nomeEvento, categoria, dataHora, descricao);
                    break;

                case 3:
                    sistema.listarEventos();
                    break;

                case 4:
                    System.out.print("Digite o nome do evento: ");
                    String nomeEventoConf = sc.nextLine();
                    System.out.print("Digite seu nome: ");
                    String nomeUser = sc.nextLine();
                    System.out.print("Digite seu email: ");
                    String emailUser = sc.nextLine();
                    System.out.print("Digite seu telefone: ");
                    String telUser = sc.nextLine();
                    Usuario u = new Usuario(nomeUser, emailUser, telUser);
                    sistema.confirmarPresenca(nomeEventoConf, u);
                    break;

                case 5:
                    sistema.salvarEventos("events.data");
                    break;

                case 6:
                    System.out.println("Saindo...");
                    return;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}