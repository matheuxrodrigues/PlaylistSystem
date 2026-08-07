package playlistsystem.service;

import playlistsystem.domain.Music;
import playlistsystem.domain.Playlist;

import java.util.Scanner;

public class PlaylistService {
    private final Scanner input = new Scanner(System.in);
    private final Playlist playlist = new Playlist();

    public void start() {
        int x;

        do {
            menu();
            x = input.nextInt();
            input.nextLine();

            switch (x) {
                case 1:
                    addMusic();
                    break;

                case 2:
                    list();
                    break;

                case 3:
                    findMusic();
                    break;

                case 4:
                    removeMusic();
                    break;

                case 5:
                    qtdMusic();
                    break;

                case 6:
                    clean();
                    break;

                case 7:
                    break;

                default:
                    System.out.println("==========================");
                    System.out.println("Opção inválida!");
            }
        } while (x != 7);
        System.out.print("Até logo!");
    }

    public void menu() {
        System.out.println("==========================");
        System.out.println("1 - Adicionar Música");
        System.out.println("2 - Listar Músicas");
        System.out.println("3 - Procurar Música");
        System.out.println("4 - Remover Música");
        System.out.println("5 - Mostrar quantidade de Músicas");
        System.out.println("6 - Limpar PlayList");
        System.out.println("7 - Sair");
        System.out.println("==========================");
        System.out.print("---> ");
    }

    public void addMusic() {

        System.out.println("==========================");
        System.out.print("Nome da Música: ");
        String name = input.nextLine();

        System.out.print("Duração: ");
        String duration = input.nextLine();

        System.out.print("Ano: ");
        int year = input.nextInt();
        input.nextLine();

        System.out.print("Artista: ");
        String artist = input.nextLine();

        Music music = new Music(name, duration, year, artist);
        playlist.getMusics().add(music);

        System.out.println("==========================");
        System.out.println("Música adicionada!");
    }

    public void list() {
        if (playlist.getMusics().isEmpty()) {
            System.out.println("==========================");
            System.out.println("Sem músicas no momento...");
        } else {
            for (int i = 0; i < playlist.getMusics().size(); i++) {
                System.out.println("==========================");
                System.out.println((i + 1) + " - " + playlist.getMusics().get(i).getName());
            }
        }
    }

    public void findMusic() {
        System.out.print("Nome da Música: ");
        String name = input.nextLine();

        for (Music music : playlist.getMusics()) {
            if (name.equalsIgnoreCase(music.getName())) {
                System.out.println("==========================");
                System.out.println("Música encontrada");
                System.out.println(music);
                return;
            }
        }
        System.out.println("==========================");
        System.out.println("Música não encontrada");
    }

    public void removeMusic() {
        System.out.print("Nome da Música: ");
        String name = input.nextLine();

        for (Music music : playlist.getMusics()) {
            if (name.equalsIgnoreCase(music.getName())) {
                System.out.println("==========================");
                playlist.getMusics().remove(music);
                System.out.println("Música removida!");
                return;
            }
        }
        System.out.println("==========================");
        System.out.println("Música não encontrada");
    }

    public void qtdMusic() {
        System.out.println("==========================");
        System.out.println("Quantidade de Músicas: " + playlist.getMusics().size());
    }

    public void clean() {
        System.out.println("Tem certeza que deseja apagar toda a Playlist? (s/n)");
        char r = input.next().toLowerCase().charAt(0);

        System.out.println("==========================");

        if (r == 's') {
            playlist.getMusics().clear();
            System.out.println("Playlist Apagada!");
        }
    }
}
