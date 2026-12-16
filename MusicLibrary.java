/**
 * MusicLibrary — хранит все записи в ОБЫЧНОМ МАССИВЕ объектов Media[].
 * Массив имеет фиксированный размер, поэтому ведём счётчик count —
 * реальное количество элементов. Добавление, удаление, поиск и
 * фильтрация написаны вручную через циклы.
 */
public class MusicLibrary {
    public static final int MAX_SIZE = 50;

    // Массив родительского типа: внутри могут лежать и Song, и Podcast (полиморфизм)
    private Media[] items = new Media[MAX_SIZE];
    private int count = 0;

    public int getCount() { return count; }
    public boolean isEmpty() { return count == 0; }
    public boolean isFull() { return count >= MAX_SIZE; }

    // Добавление. Возвращает false, если библиотека заполнена
    public boolean add(Media media) {
        if (isFull()) {
            return false;
        }
        items[count] = media;
        count++;
        return true;
    }

    // Получение по номеру (нумерация с 1). Неверный номер -> null
    public Media get(int number) {
        if (number < 1 || number > count) {
            return null;
        }
        return items[number - 1];
    }

    // Удаление по номеру: сдвигаем элементы влево, чтобы закрыть «дыру»
    public Media remove(int number) {
        if (number < 1 || number > count) {
            return null;
        }
        int index = number - 1;
        Media removed = items[index];
        for (int i = index; i < count - 1; i++) {
            items[i] = items[i + 1];
        }
        items[count - 1] = null;
        count--;
        return removed;
    }

    // Показать всю библиотеку
    public void showAll() {
        if (count == 0) {
            System.out.println("The library is empty.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + items[i]);
        }
    }

    // Поиск по названию ИЛИ исполнителю (без учёта регистра)
    public Media[] search(String keyword) {
        String key = keyword.toLowerCase();
        Media[] temp = new Media[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (items[i].getTitle().toLowerCase().contains(key)
                    || items[i].getAuthor().toLowerCase().contains(key)) {
                temp[found] = items[i];
                found++;
            }
        }
        return trim(temp, found);
    }

    // Фильтр по жанру (точное совпадение без учёта регистра)
    public Media[] filterByGenre(String genre) {
        Media[] temp = new Media[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (items[i].getGenre().equalsIgnoreCase(genre)) {
                temp[found] = items[i];
                found++;
            }
        }
        return trim(temp, found);
    }

    // Фильтр по длительности: не длиннее maxSeconds секунд
    public Media[] filterByMaxDuration(int maxSeconds) {
        Media[] temp = new Media[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (items[i].getDurationSeconds() <= maxSeconds) {
                temp[found] = items[i];
                found++;
            }
        }
        return trim(temp, found);
    }

    // Самая популярная запись (по числу прослушиваний). Если никто не играл — null
    public Media getMostPlayed() {
        Media best = null;
        for (int i = 0; i < count; i++) {
            if (items[i].getPlayCount() > 0
                    && (best == null || items[i].getPlayCount() > best.getPlayCount())) {
                best = items[i];
            }
        }
        return best;
    }

    // Общая длительность всей библиотеки (сек)
    public int getTotalDuration() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].getDurationSeconds();
        }
        return total;
    }

    // Сколько в библиотеке песен (instanceof проверяет реальный тип объекта)
    public int countSongs() {
        int songs = 0;
        for (int i = 0; i < count; i++) {
            if (items[i] instanceof Song) {
                songs++;
            }
        }
        return songs;
    }

    // Копирует первые «found» элементов во вспомогательный массив нужного размера
    private Media[] trim(Media[] temp, int found) {
        Media[] result = new Media[found];
        for (int i = 0; i < found; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    // Готовые записи для демонстрации
    public void addDemoItems() {
        add(new Song("Bohemian Rhapsody", "Queen", "Rock", 355, "A Night at the Opera"));
        add(new Song("Shape of You", "Ed Sheeran", "Pop", 234, "Divide"));
        add(new Song("Billie Jean", "Michael Jackson", "Pop", 294, "Thriller"));
        add(new Song("Smells Like Teen Spirit", "Nirvana", "Rock", 301, "Nevermind"));
        add(new Song("Blinding Lights", "The Weeknd", "Synth-pop", 200, "After Hours"));
        add(new Podcast("How to Learn Java", "Alex Smith", "Technology", 1800, 12));
        add(new Podcast("Morning Motivation", "Anna Brown", "Lifestyle", 900, 5));
    }
}
