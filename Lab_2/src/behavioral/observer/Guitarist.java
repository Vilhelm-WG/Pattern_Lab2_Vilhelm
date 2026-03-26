package behavioral.observer;

public class Guitarist implements TickListener {
    public void onTick(int beat) { System.out.println("Гітарист грає акорд на такт " + beat); }
}
