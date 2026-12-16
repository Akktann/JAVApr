/**
 * Playlist — плейлист. Тоже хранит записи в массиве Media[] со счётчиком.
 */
public class Playlist {
    public static final int MAX_SIZE = 20;

    private String name;
    private Media[] items = new Media[MAX_SIZE];
    private int count = 0;

    public Playlist(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }
    public int getCount() { return count; }

    // Есть ли запись в плейлисте
    public boolean contains(Media media) {
        for (int i = 0; i < count; i++) {
            if (items[i] == media) {
                return true;
            }
        }
        return false;
    }

    // Добавление: 0 — успешно, 1 — плейлист заполнен, 2 — уже есть
    public int add(Media media) {
        if (count >= MAX_SIZE) {
            return 1;
        }
        if (contains(media)) {
            return 2;
        }
        items[count] = media;
        count++;
        return 0;
    }

    // Удаление по номеру (с 1) со сдвигом элементов
    public boolean remove(int number) {
        if (number < 1 || number > count) {
            return false;
        }
        for (int i = number - 1; i < count - 1; i++) {
            items[i] = items[i + 1];
        }
        items[count - 1] = null;
        count--;
        return true;
    }

    // Удаление конкретной записи (если её удалили из библиотеки)
    public void remove(Media media) {
        for (int i = 0; i < count; i++) {
            if (items[i] == media) {
                remove(i + 1);
                return;
            }
        }
    }

    // Общая длительность плейлиста в секундах
    public int getTotalDuration() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].getDurationSeconds();
        }
        return total;
    }

    public void showItems() {
        if (count == 0) {
            System.out.println("   (playlist is empty)");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println("   " + (i + 1) + ". " + items[i]);
        }
    }
}
