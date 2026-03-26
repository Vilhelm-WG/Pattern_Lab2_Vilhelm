package behavioral.command;

import java.util.ArrayList;
import java.util.List;

public class Sequencer {
    private List<Command> track = new ArrayList<>();

    public void recordCommand(Command cmd) { track.add(cmd); }

    public void playTrack() {
        System.out.println("--- Запуск доріжки ---");
        for (Command cmd : track) { cmd.execute(); }
    }
}
