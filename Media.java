/**
 * Media — АБСТРАКТНЫЙ класс (абстракция).
 * Описывает то, что общее у любого аудио: название, автор, жанр, длительность.
 * Конкретные классы (Song, Podcast) наследуют его через extends.
 * Создать объект Media напрямую нельзя — только Song или Podcast.
 */
public abstract class Media {
    private String title;         // название
    private String author;        // исполнитель / ведущий
    private String genre;         // жанр / тема
    private int durationSeconds;  // длительность в секундах
    private int playCount;        // сколько раз воспроизводили

    // Конструктор (его вызывают дочерние классы через super)
    public Media(String title, String author, String genre, int durationSeconds) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        // Проверка: длительность не может быть отрицательной или нулевой
        if (durationSeconds > 0) {
            this.durationSeconds = durationSeconds;
        } else {
            this.durationSeconds = 1;
        }
        this.playCount = 0;
    }

    // ----- Getters -----
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public int getDurationSeconds() { return durationSeconds; }
    public int getPlayCount() { return playCount; }

    // ----- Setters (с проверкой данных через if) -----
    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        }
    }

    public void setAuthor(String author) {
        if (author != null && !author.trim().isEmpty()) {
            this.author = author;
        }
    }

    public void setGenre(String genre) {
        if (genre != null && !genre.trim().isEmpty()) {
            this.genre = genre;
        }
    }

    public void setDurationSeconds(int durationSeconds) {
        if (durationSeconds > 0) {
            this.durationSeconds = durationSeconds;
        }
    }

    // Увеличивает счётчик прослушиваний
    public void increasePlayCount() {
        playCount++;
    }

    // Длительность в формате мм:сс
    public String getFormattedDuration() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        if (seconds < 10) {
            return minutes + ":0" + seconds;
        }
        return minutes + ":" + seconds;
    }

    // Абстрактные методы: каждый дочерний класс ОБЯЗАН реализовать их по-своему
    public abstract String getTypeName();
    public abstract void play();

    @Override
    public String toString() {
        return "[" + getTypeName() + "] " + title + " - " + author
                + " (" + getFormattedDuration() + ", " + genre + ")";
    }
}
