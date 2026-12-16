/**
 * MusicPlayer — имитация проигрывателя.
 * Принимает объект типа Media: это может быть Song или Podcast.
 * Метод play() у каждого свой — выбирается автоматически (полиморфизм).
 */
public class MusicPlayer {
    private Media currentMedia;

    public Media getCurrentMedia() { return currentMedia; }

    public void select(Media media) {
        this.currentMedia = media;
    }

    public void showCurrentInfo() {
        if (currentMedia == null) {
            System.out.println("Nothing selected.");
            return;
        }
        System.out.println("---------- NOW PLAYING ----------");
        System.out.println("Type     : " + currentMedia.getTypeName());
        System.out.println("Title    : " + currentMedia.getTitle());
        System.out.println("Genre    : " + currentMedia.getGenre());
        System.out.println("Duration : " + currentMedia.getFormattedDuration());
        System.out.println("Plays    : " + currentMedia.getPlayCount());
        System.out.println("---------------------------------");
    }

    public void play() {
        if (currentMedia == null) {
            System.out.println("Select something first.");
            return;
        }
        showCurrentInfo();
        currentMedia.play();          // вызовется play() из Song или Podcast
        currentMedia.increasePlayCount();
    }
}
