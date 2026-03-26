package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class Metronome {
    private List<TickListener> listeners = new ArrayList<>();
    private int currentBeat = 0;

    public void subscribe(TickListener listener) { listeners.add(listener); }

    public void nextBeat() {
        currentBeat++;
        System.out.println("\n[Метроном] ТІК! Такт: " + currentBeat);
        for (TickListener listener : listeners) {
            listener.onTick(currentBeat);
        }
    }
}