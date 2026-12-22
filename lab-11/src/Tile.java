import java.util.ArrayList;
import java.util.List;
public final class Tile {
    int plants;
    final List<Creature> occupants = new ArrayList<>();
    public int plants() { return plants; }
    public List<Creature> creatures() { return List.copyOf(occupants); }
}
