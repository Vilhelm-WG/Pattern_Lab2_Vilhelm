package behavioral.chain;

public abstract class AudioEffect {
    private AudioEffect nextEffect;

    public AudioEffect linkWith(AudioEffect next) {
        this.nextEffect = next;
        return next;
    }

    public void process(String signal) {
        String modifiedSignal = applyEffect(signal);
        System.out.println(modifiedSignal);
        if (nextEffect != null) {
            nextEffect.process(modifiedSignal); // Передаємо далі по ланцюжку
        }
    }

    protected abstract String applyEffect(String signal);
}