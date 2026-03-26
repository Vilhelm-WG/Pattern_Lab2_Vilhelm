package behavioral.observer;

public class Drummer implements TickListener {
    public void onTick(int beat) { System.out.println("Барабанщик б'є в бочку на такт " + beat); }
}
