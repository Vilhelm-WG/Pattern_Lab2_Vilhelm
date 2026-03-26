package structural;

// Імпортуємо наші класи з підпакетів
import structural.adapter.SynthAdapter;
import structural.adapter.ThirdPartySynth;
import structural.bridge.*;
import structural.composite.Note;
import structural.composite.Playable;
import structural.composite.Accord;
import structural.decorator.FlatDecorator;
import structural.decorator.SharpDecorator;
import structural.facade.ScaleMakerFacade;
import structural.flyweight.NoteFactory;
import structural.proxy.AudioNoteProxy;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Патерн Composite (Компонувальник) ===");

        // Створюємо чисті ноти
        Playable doNote = new Note("До (C)");
        Playable miNote = new Note("Мі (E)");
        Playable solNote = new Note("Соль (G)");

        // Збираємо їх у мажорний акорд
        Accord cMajorChord = new Accord("Акорд До-мажор (C Major)");
        cMajorChord.addNote(doNote);
        cMajorChord.addNote(miNote);
        cMajorChord.addNote(solNote);
        cMajorChord.play();


        System.out.println("\n=== 2. Патерн Decorator (Декоратор) ===");

        // Звичайна нота
        Playable reNote = new Note("Ре (D)");
        reNote.play();

        // Обгортаємо ноту в Дієз
        Playable reSharp = new SharpDecorator(new Note("Ре (D)"));
        reSharp.play();

        // Обгортаємо ноту в Бемоль
        Playable miFlat = new FlatDecorator(new Note("Мі (E)"));
        miFlat.play();

        System.out.println("\n=== 3. Патерн Facade (Фасад) ===");

        // Створюємо наш генератор гам
        ScaleMakerFacade scaleMaker = new ScaleMakerFacade();

        // Клієнтському коду не треба знати про дієзи та бемолі
        // Він просто просить готові гами
        Playable majorScale = scaleMaker.makeCMajorScale();
        majorScale.play();

        Playable minorScale = scaleMaker.makeCMinorScale();
        minorScale.play();
        System.out.println("\n=== 4. Патерн Flyweight (Легковаговик) ===");

        // Просимо фабрику дати нам ноти
        Playable note1 = NoteFactory.getNote("До (C)");
        Playable note2 = NoteFactory.getNote("До (C)");
        Playable note3 = NoteFactory.getNote("Ре (D)");
        Playable note4 = NoteFactory.getNote("До (C)"); // Знову просимо "До"

        // Перевіряємо, чи зекономили ми пам'ять.
        // Оператор '==' перевіряє, чи це один і той самий об'єкт у пам'яті ПК
        System.out.println("Чи note1 і note2 — це один об'єкт у пам'яті? " + (note1 == note2));
        System.out.println("Чи note1 і note4 — це один об'єкт у пам'яті? " + (note1 == note4));

        note1.play();
        note3.play();



        System.out.println("\n=== 5. Патерн Adapter (Адаптер) ===");

        // 1. Створюємо чужий несумісний синтезатор
        ThirdPartySynth myHardwareSynth = new ThirdPartySynth();

        // 2. Створюємо звичайну ноту "Ля" (як ми це робили завжди)
        Playable normalLa = new Note("Ля (A)");
        System.out.print("Звичайна нота: ");
        normalLa.play();

        // 3. Тепер беремо ту саму ноту "Ля", але пропускаємо через Адаптер!
        // Зверни увагу: для нашої програми adaptedLa — це звичайний Playable
        Playable adaptedLa = new SynthAdapter(myHardwareSynth, "Ля (A)");
        Playable adaptedDo = new SynthAdapter(myHardwareSynth, "До (C)");

        adaptedLa.play(); // Виведе частоту 440.0 Hz
        adaptedDo.play(); // Виведе частоту 261.63 Hz


        System.out.println("\n=== 6. Патерн Proxy (Замісник) ===");

        // 1. Створюємо список нот через Проксі.
        // Це відбувається миттєво, завантаження великих файлів не стартує!
        Playable proxyDo = new AudioNoteProxy("do_studio_grand_piano.wav");
        Playable proxyRe = new AudioNoteProxy("re_studio_grand_piano.wav");

        System.out.println("--- Проксі-об'єкти успішно створені. Оперативну пам'ять не витрачено. ---");

        // 2. Тепер клієнт реально просить заграти ноту "До"
        System.out.println("\nКлієнт натискає кнопку 'Play' для першої ноти:");
        proxyDo.play(); // Тільки зараз піде завантаження з диска!

        // 3. Просимо заграти ноту "До" ЩЕ РАЗ
        System.out.println("\nКлієнт натискає 'Play' для тієї ж ноти ще раз:");
        proxyDo.play(); // Завантаження більше не буде, файл вже кешовано в пам'яті завдяки проксі!

        System.out.println("\n=== 7. Патерн Bridge (Міст) ===");

        // 1. Створюємо наші інструменти
        Instrument myPiano = new Piano();
        Instrument myViolin = new Violin();

        // 2. Створюємо мелодію і передаємо їй Піаніно через конструктор
        Melody myArpeggio = new Arpeggio(myPiano, "До", "Мі", "Соль", "До (октава)");

        System.out.println("Виступ 1:");
        myArpeggio.playMelody();

        // 3. А тепер магія Моста: міняємо інструмент на льоту, не змінюючи саму мелодію!
        System.out.println("\nВиступ 2 (зміна інструменту):");
        myArpeggio.setInstrument(myViolin);
        myArpeggio.playMelody();

        System.out.println("\n=== Мікс патернів: Гамма з альтерованими нотами ===");
        Accord customAccord = new Accord("Фрагмент з дієзами");
        customAccord.addNote(doNote);
        customAccord.addNote(new SharpDecorator(doNote)); // До-дієз
        customAccord.addNote(reNote);
        customAccord.play();
    }
}