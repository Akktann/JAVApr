/**
 * Podcast — подкаст. Тоже наследует Media, но ведёт себя иначе.
 */
public class Podcast extends Media {
    private int episodeNumber;

    public Podcast(String title, String host, String topic, int durationSeconds, int episodeNumber) {
        super(title, host, topic, durationSeconds);
        if (episodeNumber > 0) {
            this.episodeNumber = episodeNumber;
        } else {
            this.episodeNumber = 1;
        }
    }

    public int getEpisodeNumber() { return episodeNumber; }

    public void setEpisodeNumber(int episodeNumber) {
        if (episodeNumber > 0) {
            this.episodeNumber = episodeNumber;
        }
    }

    @Override
    public String getTypeName() {
        return "Podcast";
    }

    @Override
    public void play() {
        System.out.println("Host    : " + getAuthor());
        System.out.println("Episode : #" + episodeNumber);
        System.out.print("Playing podcast: [");
        for (int i = 0; i < 20; i++) {
            System.out.print("~");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                // игнорируем
            }
        }
        System.out.println("] Episode finished!");
    }

    @Override
    public String toString() {
        return super.toString() + " | episode #" + episodeNumber;
    }
}
