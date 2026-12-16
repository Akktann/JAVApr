import java.util.Scanner;

/**
 * Main — главное меню программы (цикл while + switch).
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static MusicLibrary library = new MusicLibrary();
    private static Playlist[] playlists = new Playlist[10];
    private static int playlistCount = 0;
    private static MusicPlayer player = new MusicPlayer();

    public static void main(String[] args) {
        library.addDemoItems();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Your choice: ");
            System.out.println();

            switch (choice) {
                case 1: library.showAll(); break;
                case 2: addNewItem(); break;
                case 3: removeItem(); break;
                case 4: searchItem(); break;
                case 5: createPlaylist(); break;
                case 6: viewPlaylists(); break;
                case 7: addToPlaylist(); break;
                case 8: removeFromPlaylist(); break;
                case 9: playItem(); break;
                case 10: filterItems(); break;
                case 11: showStatistics(); break;
                case 0:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 0 to 11.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=================================");
        System.out.println("      MUSIC MANAGEMENT SYSTEM");
        System.out.println("=================================");
        System.out.println("1. View All Songs");
        System.out.println("2. Add New Song");
        System.out.println("3. Remove Song");
        System.out.println("4. Search Song");
        System.out.println("5. Create Playlist");
        System.out.println("6. View Playlists");
        System.out.println("7. Add Song to Playlist");
        System.out.println("8. Remove Song from Playlist");
        System.out.println("9. Play Song");
        System.out.println("10. Filter (by genre / duration)");
        System.out.println("11. Statistics");
        System.out.println("0. Exit");
        System.out.println("---------------------------------");
    }

    // ---------- Безопасный ввод ----------
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    // Печать массива результатов поиска/фильтра
    private static void printResults(Media[] results) {
        if (results.length == 0) {
            System.out.println("Nothing found.");
            return;
        }
        System.out.println("Found " + results.length + " item(s):");
        for (int i = 0; i < results.length; i++) {
            System.out.println((i + 1) + ". " + results[i]);
        }
    }

    // ---------- Функции ----------
    private static void addNewItem() {
        // Проверка: массив переполнен?
        if (library.isFull()) {
            System.out.println("The library is full (max " + MusicLibrary.MAX_SIZE
                    + "). Remove something first.");
            return;
        }
        System.out.println("1. Song");
        System.out.println("2. Podcast");
        int type = readInt("Type (0 to cancel): ");
        if (type == 0) {
            return;
        }
        if (type != 1 && type != 2) {
            System.out.println("Invalid type.");
            return;
        }

        String title = readText("Title: ");
        String author = readText(type == 1 ? "Artist: " : "Host: ");
        String genre = readText(type == 1 ? "Genre: " : "Topic: ");
        int minutes = readInt("Duration - minutes: ");
        int seconds = readInt("Duration - seconds: ");

        // Проверка граничных условий: отрицательные и нулевые значения
        if (minutes < 0 || seconds < 0 || seconds > 59 || (minutes == 0 && seconds == 0)) {
            System.out.println("Invalid duration. Nothing was added.");
            return;
        }
        int duration = minutes * 60 + seconds;

        if (type == 1) {
            String album = readText("Album: ");
            library.add(new Song(title, author, genre, duration, album));
        } else {
            int episode = readInt("Episode number: ");
            if (episode <= 0) {
                System.out.println("Episode number must be positive. Nothing was added.");
                return;
            }
            library.add(new Podcast(title, author, genre, duration, episode));
        }
        System.out.println("Added successfully!");
    }

    private static void removeItem() {
        if (library.isEmpty()) {
            System.out.println("The library is empty.");
            return;
        }
        library.showAll();
        int number = readInt("Enter number to remove (0 to cancel): ");
        if (number == 0) {
            return;
        }
        Media removed = library.remove(number);
        if (removed == null) {
            System.out.println("There is no item with this number.");
            return;
        }
        // Убираем запись и из всех плейлистов
        for (int i = 0; i < playlistCount; i++) {
            playlists[i].remove(removed);
        }
        System.out.println("Removed: " + removed);
    }

    private static void searchItem() {
        String keyword = readText("Enter title or artist: ");
        printResults(library.search(keyword));
    }

    private static void filterItems() {
        System.out.println("1. By genre");
        System.out.println("2. By max duration (minutes)");
        int choice = readInt("Choose filter (0 to cancel): ");
        if (choice == 1) {
            String genre = readText("Genre: ");
            printResults(library.filterByGenre(genre));
        } else if (choice == 2) {
            int minutes = readInt("Max duration in minutes: ");
            if (minutes <= 0) {
                System.out.println("Duration must be a positive number.");
                return;
            }
            printResults(library.filterByMaxDuration(minutes * 60));
        } else if (choice != 0) {
            System.out.println("Invalid choice.");
        }
    }

    private static void createPlaylist() {
        if (playlistCount >= playlists.length) {
            System.out.println("Maximum number of playlists reached (" + playlists.length + ").");
            return;
        }
        String name = readText("Playlist name: ");
        for (int i = 0; i < playlistCount; i++) {
            if (playlists[i].getName().equalsIgnoreCase(name)) {
                System.out.println("A playlist with this name already exists.");
                return;
            }
        }
        playlists[playlistCount] = new Playlist(name);
        playlistCount++;
        System.out.println("Playlist \"" + name + "\" created!");
    }

    private static void viewPlaylists() {
        if (playlistCount == 0) {
            System.out.println("No playlists yet. Create one first.");
            return;
        }
        for (int i = 0; i < playlistCount; i++) {
            Playlist p = playlists[i];
            int total = p.getTotalDuration();
            System.out.println((i + 1) + ". " + p.getName() + " (" + p.getCount()
                    + " items, total " + (total / 60) + " min " + (total % 60) + " sec)");
            p.showItems();
        }
    }

    private static Playlist choosePlaylist() {
        if (playlistCount == 0) {
            System.out.println("No playlists yet. Create one first.");
            return null;
        }
        for (int i = 0; i < playlistCount; i++) {
            System.out.println((i + 1) + ". " + playlists[i].getName());
        }
        int number = readInt("Choose playlist number (0 to cancel): ");
        if (number < 1 || number > playlistCount) {
            if (number != 0) {
                System.out.println("Invalid playlist number.");
            }
            return null;
        }
        return playlists[number - 1];
    }

    private static void addToPlaylist() {
        if (library.isEmpty()) {
            System.out.println("The library is empty.");
            return;
        }
        Playlist playlist = choosePlaylist();
        if (playlist == null) {
            return;
        }
        System.out.println();
        library.showAll();
        int number = readInt("Enter number to add (0 to cancel): ");
        if (number == 0) {
            return;
        }
        Media media = library.get(number);
        if (media == null) {
            System.out.println("There is no item with this number.");
            return;
        }
        int result = playlist.add(media);
        if (result == 0) {
            System.out.println("Added to \"" + playlist.getName() + "\": " + media.getTitle());
        } else if (result == 1) {
            System.out.println("The playlist is full (max " + Playlist.MAX_SIZE + ").");
        } else {
            System.out.println("This item is already in the playlist.");
        }
    }

    private static void removeFromPlaylist() {
        Playlist playlist = choosePlaylist();
        if (playlist == null) {
            return;
        }
        if (playlist.getCount() == 0) {
            System.out.println("This playlist is empty.");
            return;
        }
        System.out.println();
        playlist.showItems();
        int number = readInt("Enter number to remove (0 to cancel): ");
        if (number == 0) {
            return;
        }
        if (playlist.remove(number)) {
            System.out.println("Removed from the playlist.");
        } else {
            System.out.println("There is no item with this number.");
        }
    }

    private static void playItem() {
        if (library.isEmpty()) {
            System.out.println("The library is empty.");
            return;
        }
        library.showAll();
        int number = readInt("Enter number to play (0 to cancel): ");
        if (number == 0) {
            return;
        }
        Media media = library.get(number);
        if (media == null) {
            System.out.println("There is no item with this number.");
            return;
        }
        player.select(media);
        player.play();
    }

    private static void showStatistics() {
        int total = library.getTotalDuration();
        System.out.println("Total items   : " + library.getCount() + " / " + MusicLibrary.MAX_SIZE);
        System.out.println("Songs         : " + library.countSongs());
        System.out.println("Podcasts      : " + (library.getCount() - library.countSongs()));
        System.out.println("Total duration: " + (total / 3600) + " h " + ((total % 3600) / 60) + " min");
        Media top = library.getMostPlayed();
        if (top == null) {
            System.out.println("Most played   : nothing has been played yet");
        } else {
            System.out.println("Most played   : " + top.getTitle() + " (" + top.getPlayCount() + " plays)");
        }
    }
}
