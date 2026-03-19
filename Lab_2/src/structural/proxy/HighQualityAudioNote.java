package structural.proxy;

import structural.composite.Playable;

// Справжній "важкий" об'єкт
public class HighQualityAudioNote implements Playable {
    private String fileName;

    public HighQualityAudioNote(String fileName) {
        this.fileName = fileName;
        loadFromDisk(); // Важка операція виконується одразу при створенні!
    }

    private void loadFromDisk() {
        System.out.println("[Важка операція] Завантаження 50MB WAV файлу з диска: " + fileName + "...");
        // Імітація того, що файл довго вантажиться
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
    }

    @Override
    public void play() {
        System.out.println("Відтворюється кришталево чистий студійний запис: " + fileName);
    }
}