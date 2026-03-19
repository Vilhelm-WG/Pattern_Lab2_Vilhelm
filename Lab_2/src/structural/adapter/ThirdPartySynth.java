package structural.adapter;

// Це імітація "чужого" коду. Ми не можемо його змінювати.
// Він не знає про наш інтерфейс Playable і працює лише з Герцами.
public class ThirdPartySynth {
    public void playFrequency(double hz) {
        System.out.println("[Синтезатор] Відтворює звук на частоті: " + hz + " Hz");
    }
}