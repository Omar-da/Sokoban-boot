import java.util.*;

public class Game {

    private Coordinate dimensions;
    private HashSet<Coordinate> goals;

    private HashSet<Coordinate> walls;
    private State initialState;

    private int levelNum;

    public Game(int levelNum) throws Exception {
        this.levelNum = levelNum;
        dimensions = Level.getDimensions(this.levelNum - 1);
        goals = Level.getGoals(this.levelNum - 1);
        initialState = new State(Level.getPlayer(this.levelNum - 1), Level.getBoxes(this.levelNum - 1));
        walls = Level.getWalls(this.levelNum - 1);
    }

    public void printBoard(State state) {
        for(int i = 0; i < dimensions.getX() ; i++)
        {
            for(int j = 0; j < dimensions.getY(); j++){
                if(walls.contains(new Coordinate(i, j)))
                    System.out.print('X');
                else if(i == state.getP().getX() && j == state.getP().getY())
                    System.out.print('P');
                else if(goals.contains(new Coordinate(i, j)) && state.getBoxes().contains(new Coordinate(i, j)))
                    System.out.print('$');
                else if(goals.contains(new Coordinate(i, j)))
                    System.out.print('*');
                else if(state.getBoxes().contains(new Coordinate(i, j)))
                    System.out.print('#');
                else
                    System.out.print(' ');
                System.out.print(' ');
            }
            System.out.println();
        }
    }

    public boolean isAllowedMove(State state, char dir) {
        HashSet<Coordinate> boxes = state.getBoxes();
        Coordinate p = state.getP();

        switch (dir) {
            case 'w':
                if (walls.contains(new Coordinate(p.getX() - 1, p.getY())) ||
                        (boxes.contains(new Coordinate(p.getX() - 1, p.getY())) && boxes.contains(new Coordinate(p.getX() - 2, p.getY()))) ||
                        (boxes.contains(new Coordinate(p.getX() - 1, p.getY())) && walls.contains(new Coordinate(p.getX() - 2, p.getY()))))
                    return false;
                break;
            case 's':
                if (walls.contains(new Coordinate(p.getX() + 1, p.getY())) ||
                        (boxes.contains(new Coordinate(p.getX() + 1, p.getY())) && boxes.contains(new Coordinate(p.getX() + 2, p.getY()))) ||
                        (boxes.contains(new Coordinate(p.getX() + 1, p.getY())) && walls.contains(new Coordinate(p.getX() + 2, p.getY()))))
                    return false;
                break;
            case 'd':
                if (walls.contains(new Coordinate(p.getX(), p.getY() + 1)) ||
                        (boxes.contains(new Coordinate(p.getX(), p.getY() + 1)) && boxes.contains(new Coordinate(p.getX(), p.getY() + 2))) ||
                        (boxes.contains(new Coordinate(p.getX(), p.getY() + 1)) && walls.contains(new Coordinate(p.getX(), p.getY() + 2))))
                    return false;
                break;
            case 'a':
                if (walls.contains(new Coordinate(p.getX(), p.getY() - 1)) ||
                        (boxes.contains(new Coordinate(p.getX(), p.getY() - 1)) && boxes.contains(new Coordinate(p.getX(), p.getY() - 2)))||
                        (boxes.contains(new Coordinate(p.getX(), p.getY() - 1)) && walls.contains(new Coordinate(p.getX(), p.getY() - 2))))
                    return false;
                break;
            default:
                return true;
        }
        return true;
    }

    public State move(State state, char dir) {
        State newState = state.copy();
        Coordinate p = newState.getP();
        HashSet<Coordinate> boxes = newState.getBoxes();

        switch (dir) {
            case 'w':
                if (boxes.contains(new Coordinate(p.getX() - 1, p.getY()))) {
                    boxes.remove(new Coordinate(p.getX() - 1, p.getY()));
                    boxes.add(new Coordinate(p.getX() - 2, p.getY()));
                }
                p.decreaseX();
                break;
            case 's':
                if (boxes.contains(new Coordinate(p.getX() + 1, p.getY()))) {
                    boxes.remove(new Coordinate(p.getX() + 1, p.getY()));
                    boxes.add(new Coordinate(p.getX() + 2, p.getY()));
                }
                p.increaseX();
                break;
            case 'd':
                if (boxes.contains(new Coordinate(p.getX(), p.getY() + 1))) {
                    boxes.remove(new Coordinate(p.getX(), p.getY() + 1));
                    boxes.add(new Coordinate(p.getX(), p.getY() + 2));
                }
                p.increaseY();
                break;
            case 'a':
                if (boxes.contains(new Coordinate(p.getX(), p.getY() - 1))) {
                    boxes.remove(new Coordinate(p.getX(), p.getY() - 1));
                    boxes.add(new Coordinate(p.getX(), p.getY() - 2));
                }
                p.decreaseY();
                break;
        }

        return newState;
    }

    public boolean isTerminal(State state) {
        for(Coordinate goal : goals) {
            if(!state.getBoxes().contains(new Coordinate(goal.getX(), goal.getY())))
                return false;
        }

        return true;
    }

    public void play() {
        Set<Character> allowedKeys = Set.of('w', 's', 'd', 'a');
        State currentState = new State(initialState.getP(), initialState.getBoxes());
        printBoard(currentState);

        while(!isTerminal(currentState)) {
            Scanner input = new Scanner(System.in);
            char dir = input.nextLine().charAt(0);
            if (!allowedKeys.contains(dir)) {
                System.out.println("Invalid input! Try again");
                continue;
            }
            if(isAllowedMove(currentState, dir))
                currentState = move(currentState, dir);
            printBoard(currentState);
        }

        System.out.println("You Won");
    }

    public void solve() throws InterruptedException {
        ArrayList<State> path = search(initialState);
        for (int i = 0; i < path.size(); i++)
        {
            System.out.println("##########################");
            if(i > 0) {
                System.out.println("Step " + i + ":");
                printBoard(path.get(i));
                Thread.sleep(800);
            }
            else {
                System.out.println("Level " + levelNum);
                printBoard(path.get(i));
                Thread.sleep(4000);
            }
        }
    }

    private ArrayList<State> getAdjacentStates(State state) {
        ArrayList<State> adjacentNodes = new ArrayList<>();
        if(isAllowedMove(state, 'w'))
            adjacentNodes.add(this.move(state, 'w'));
        if(isAllowedMove(state, 's'))
            adjacentNodes.add(this.move(state, 's'));
        if(isAllowedMove(state, 'd'))
            adjacentNodes.add(this.move(state, 'd'));
        if(isAllowedMove(state, 'a'))
            adjacentNodes.add(this.move(state, 'a'));

        return adjacentNodes;
    }

    private int heuristic(State s) {
        int h = 0;

        // copy goals to mark assigned
        HashSet<Coordinate> remainingGoals = new HashSet<>(goals);
        HashSet<Coordinate> remainingBoxes = new HashSet<>(s.getBoxes());

        while (!remainingBoxes.isEmpty()) {
            int minDist = Integer.MAX_VALUE;
            Coordinate closestBox = null;
            Coordinate closestGoal = null;

            for (Coordinate box : remainingBoxes) {
                for (Coordinate goal : remainingGoals) {
                    int dist = Math.abs(box.getX() - goal.getX()) + Math.abs(box.getY() - goal.getY());
                    if (dist < minDist) {
                        minDist = dist;
                        closestBox = box;
                        closestGoal = goal;
                    }
                }
            }

            if (closestBox != null && closestGoal != null) {
                h += minDist;
                remainingBoxes.remove(closestBox);
                remainingGoals.remove(closestGoal);
            }
        }

        return h;
    }

    public ArrayList<State> search(State start) {
        PriorityQueue<State> openedStates = new PriorityQueue<>();
        HashSet<State> closedStates = new HashSet<>();

        start.setF(start.getG() + heuristic(start));
        openedStates.add(start);

        State currentState;
        ArrayList<State> adjacentStates;

        while(!openedStates.isEmpty()) {
            currentState = openedStates.poll();
            if (closedStates.contains(currentState))
                continue;
            closedStates.add(currentState);

            if (isTerminal(currentState))
                return generatePath(currentState);

            adjacentStates = getAdjacentStates(currentState);

            if(!adjacentStates.isEmpty()) {
                for (State adjacentState : adjacentStates)
                {
                    if(isDeadlock(adjacentState))
                        continue;
                    adjacentState.setParent(currentState);
                    if(!closedStates.contains(adjacentState))
                    {
                        State newState = adjacentState.copy();
                        newState.setParent(currentState);
                        newState.setG(adjacentState.getParent().getG() + 1);
                        newState.setF(newState.getG() + heuristic(newState));
                        openedStates.add(newState);
                    }
                }
            }
        }

        return new ArrayList<>();
    }

    private ArrayList<State> generatePath(State leafState) {
        ArrayList<State> path = new ArrayList<>();
        path.add(leafState);
        while (leafState.getParent() != null) {
            leafState = leafState.getParent();
            path.add(leafState);
        }
        Collections.reverse(path);
        return path;
    }

    private boolean isDeadlock(State s) {
        for (Coordinate box : s.getBoxes()) {
            if (goals.contains(box)) continue;

            boolean wallUp    = walls.contains(new Coordinate(box.getX()-1, box.getY()));
            boolean wallDown  = walls.contains(new Coordinate(box.getX()+1, box.getY()));
            boolean wallLeft  = walls.contains(new Coordinate(box.getX(), box.getY()-1));
            boolean wallRight = walls.contains(new Coordinate(box.getX(), box.getY()+1));

            if ((wallUp && wallLeft) ||
                    (wallUp && wallRight) ||
                    (wallDown && wallLeft) ||
                    (wallDown && wallRight)) {
                return true;
            }
        }
        return false;
    }


}
