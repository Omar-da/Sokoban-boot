import java.util.Comparator;
import java.util.HashSet;
import java.util.Objects;

public class State implements Comparable<State> {
    private int f;
    private int g = 0;
    private State parent;
    private Coordinate p;
    private HashSet<Coordinate> boxes;

    public State(Coordinate p, HashSet<Coordinate> boxes) {
        this.p = p;
        this.boxes = boxes;
    }

    public State(int f, int g, State parent, Coordinate p, HashSet<Coordinate> boxes) {
        this.f = f;
        this.g = g;
        this.parent = parent;
        this.p = p;
        this.boxes = boxes;
    }

    public State() {
    }

    public Coordinate getP() {
        return p;
    }

    public HashSet<Coordinate> getBoxes() {
        return boxes;
    }

    public State getParent() {
        return parent;
    }

    public int getF() {
        return f;
    }

    public int getG() {
        return g;
    }

    public void setParent(State parent) {
        this.parent = parent;
    }

    public void setF(int f) {
        this.f = f;
    }

    public void setG(int g) {
        this.g = g;
    }

    public State copy() {
        Coordinate newPlayer = new Coordinate(this.p.getX(), this.p.getY());

        HashSet<Coordinate> newBoxes = new HashSet<>();
        for (Coordinate c : this.boxes) {
            newBoxes.add(new Coordinate(c.getX(), c.getY()));
        }

        return new State(this.f, this.g, this.parent, newPlayer, newBoxes);
    }

    @Override
    public int compareTo(State other) {
        return Double.compare(this.f, other.f);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof State)) return false;
        State other = (State) o;
        return this.p.equals(other.p) &&
                this.boxes.equals(other.boxes);
    }


    @Override
    public int hashCode() {
        return Objects.hash(p, boxes);
    }

}
