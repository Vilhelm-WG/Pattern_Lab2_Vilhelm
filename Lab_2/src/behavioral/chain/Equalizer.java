package behavioral.chain;

public class Equalizer extends AudioEffect {
    protected String applyEffect(String signal) { return signal + " -> [Еквалайзер: додано баси]"; }
}