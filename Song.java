/**
 * Song — песня. Наследует Media (extends) и добавляет альбом.
 */
public class Song extends Media {
    private String album;

    public Song(String title, String artist, String genre, int durationSeconds, String album) {
        super(title, artist, genre, durationSeconds); // вызов конструктора родителя
        this.album = album;
    }

    public String getAlbum() { return album; }

    public void setAlbum(String album) {
        if (album != null && !album.trim().isEmpty()) {
            this.album = album;
        }
    }

    // Переопределение методов родителя (полиморфизм)
    @Override
    public String getTypeName() {
        return "Song";
    }

    @Override
    public void play() {
        System.out.println("Artist : " + getAuthor());
        System.out.println("Album  : " + album);
        System.out.print("Playing song: [");
        for (int i = 0; i < 20; i++) {
            System.out.print("=");
            pause(100);
        }
        System.out.println("] Finished!");
    }

    @Override
    public String toString() {
        return super.toString() + " | album: " + album;
    }

    // Небольшая пауза для эффекта «воспроизведения»
    private void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            // игнорируем — это просто имитация
        }
    }
}
