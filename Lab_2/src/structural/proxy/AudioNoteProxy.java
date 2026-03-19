package structural.proxy;

import structural.composite.Playable;

// Замісник (Proxy), який відкладає створення важкого об'єкта до останнього моменту
public class AudioNoteProxy implements Playable {
    private String fileName;

    // Посилання на реальний об'єкт (спочатку воно порожнє)
    private HighQualityAudioNote realAudioNote;

    public AudioNoteProxy(String fileName) {
        this.fileName = fileName;
        // Зверни увагу: ми НЕ завантажуємо файл тут. Створення миттєве!
        System.out.println("[Proxy] Створено віртуальну заглушку для " + fileName);
    }

    @Override
    public void play() {
        // "Лінива" ініціалізація: створюємо реальний об'єкт лише тоді, коли нас попросили заграти
        if (realAudioNote == null) {
            System.out.println("[Proxy] Перехоплено виклик play(). Починаємо реальне завантаження...");
            realAudioNote = new HighQualityAudioNote(fileName);
        }

        // Передаємо запит реальному об'єкту
        realAudioNote.play();
    }
}