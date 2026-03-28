import java.util.ArrayList;
import java.util.Scanner;

// ============================================================
// 1️⃣ CLASSE MUSICA
// ============================================================
class Musica {
    private String titulo;
    private String artista;
    private int duracaoSegundos;
    private String genero;

    public Musica(String titulo, String artista, int duracaoSegundos, String genero) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracaoSegundos = duracaoSegundos;
        this.genero = genero;
    }

    public void exibir() {
        System.out.printf("🎵 %-20s | %-15s | %-5s | %s%n",
                titulo, artista, getDuracaoFormatada(), genero);
    }

    public String getDuracaoFormatada() {
        int minutos = duracaoSegundos / 60;
        int segundos = duracaoSegundos % 60;
        return String.format("%d:%02d", minutos, segundos);
    }

    public boolean contemTitulo(String busca) {
        return titulo.toLowerCase().contains(busca.toLowerCase());
    }

    public boolean contemArtista(String busca) {
        return artista.toLowerCase().contains(busca.toLowerCase());
    }

    // Getters para lógica de estatísticas no Main
    public int getDuracaoSegundos() { return duracaoSegundos; }
    public String getGenero() { return genero; }
}

// ============================================================
// 2️⃣ CLASSE PLAYLIST
// ============================================================
class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
    }

    public void removerMusica(int indice) {
        if (indice >= 0 && indice < musicas.size()) {
            musicas.remove(indice);
        } else {
            System.out.println("❌ Índice inválido!");
        }
    }

    public void listarMusicas() {
        System.out.println("\n--- Playlist: " + nome + " ---");
        if (musicas.isEmpty()) {
            System.out.println("Vazia.");
        } else {
            for (int i = 0; i < musicas.size(); i++) {
                System.out.print((i + 1) + ". ");
                musicas.get(i).exibir();
            }
        }
    }

    public int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) total += m.getDuracaoSegundos();
        return total;
    }

    public int getQuantidadeMusicas() {
        return musicas.size();
    }

    public String getNome() { return nome; }
    public ArrayList<Musica> getMusicas() { return musicas; }
}

// ============================================================
// 3️⃣ CLASSE USUARIO
// ============================================================
class Usuario {
    private String nome;
    private ArrayList<Playlist> playlists;

    public Usuario(String nome) {
        this.nome = nome;
        this.playlists = new ArrayList<>();
    }

    public void criarPlaylist(String nome) {
        playlists.add(new Playlist(nome));
        System.out.println("✅ Playlist '" + nome + "' criada!");
    }

    public Playlist getPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) {
            return playlists.get(indice);
        }
        return null;
    }

    public void listarPlaylists() {
        System.out.println("\nPlaylists de " + nome + ":");
        if (playlists.isEmpty()) {
            System.out.println("Nenhuma playlist criada.");
        } else {
            for (int i = 0; i < playlists.size(); i++) {
                System.out.println(i + ". " + playlists.get(i).getNome());
            }
        }
    }
}

// ============================================================
// 🚀 CLASSE PRINCIPAL (O Sistema)
// ============================================================
public class StreamingMusicaAluno {
    static Scanner scanner = new Scanner(System.in);
    static Playlist acervoGeral = new Playlist("Acervo Geral");
    static Usuario usuario = new Usuario("Estudante POO");

    public static void main(String[] args) {
        popularDadosTeste();
        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\n🎵 Sistema encerrado.");
    }

    public static void exibirMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("      STREAMING REFATORADO 2026");
        System.out.println("=".repeat(40));
        System.out.println("1. Cadastrar Música no Acervo");
        System.out.println("2. Listar Acervo Completo");
        System.out.println("3. Buscar por Título");
        System.out.println("4. Buscar por Artista");
        System.out.println("5. Criar Playlist");
        System.out.println("6. Ver Minhas Playlists");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    public static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> cadastrarMusica();
            case 2 -> acervoGeral.listarMusicas();
            case 3 -> buscarPorTitulo();
            case 4 -> buscarPorArtista();
            case 5 -> {
                System.out.print("Nome da playlist: ");
                usuario.criarPlaylist(scanner.nextLine());
            }
            case 6 -> usuario.listarPlaylists();
            case 0 -> {}
            default -> System.out.println("❌ Opção inválida!");
        }
    }

    public static void cadastrarMusica() {
        System.out.print("Título: ");
        String t = scanner.nextLine();
        System.out.print("Artista: ");
        String a = scanner.nextLine();
        System.out.print("Duração (seg): ");
        int d = lerOpcao();
        System.out.print("Gênero: ");
        String g = scanner.nextLine();

        acervoGeral.adicionarMusica(new Musica(t, a, d, g));
        System.out.println("✅ Música adicionada ao acervo!");
    }

    public static void buscarPorTitulo() {
        System.out.print("Digite o título: ");
        String busca = scanner.nextLine();
        for (Musica m : acervoGeral.getMusicas()) {
            if (m.contemTitulo(busca)) m.exibir();
        }
    }

    public static void buscarPorArtista() {
        System.out.print("Digite o artista: ");
        String busca = scanner.nextLine();
        for (Musica m : acervoGeral.getMusicas()) {
            if (m.contemArtista(busca)) m.exibir();
        }
    }

    public static int lerOpcao() {
        try { return Integer.parseInt(scanner.nextLine()); }
        catch (Exception e) { return -1; }
    }

    public static void popularDadosTeste() {
        acervoGeral.adicionarMusica(new Musica("The Price of Agony", "Fit For a King", 287, "Rock"));
        acervoGeral.adicionarMusica(new Musica("Smells Like Teen Spirit", "Nirvana", 301, "Rock"));
    }
}