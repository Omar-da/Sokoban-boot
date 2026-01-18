import java.util.ArrayList;
import java.util.HashSet;

public class Level {

    private final static char[][][] levels = {
            // 1
            {
                    {' ',' ','X','X','X','X','X',' '},
                    {'X','X','X',' ',' ',' ','X',' '},
                    {'X','*','P','#',' ',' ','X',' '},
                    {'X','X','X',' ','#','*','X',' '},
                    {'X','*','X','X','#',' ','X',' '},
                    {'X',' ','X',' ','*',' ','X','X'},
                    {'X','#',' ','$','#','#','*','X'},
                    {'X',' ',' ',' ','*',' ',' ','X'},
                    {'X','X','X','X','X','X','X','X'},
            },
            // 2
            {
                    {' ', ' ', ' ', ' ', 'X', 'X', 'X', 'X', 'X', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                    {' ', ' ', ' ', ' ', 'X', ' ', ' ', ' ', 'X', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                    {' ', ' ', ' ', ' ', 'X', '#', ' ', ' ', 'X', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                    {' ', ' ', 'X', 'X', 'X', ' ', ' ', '#', 'X', 'X', 'X', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                    {' ', ' ', 'X', ' ', ' ', '#', ' ', ' ', '#', ' ', 'X', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                    {'X', 'X', 'X', ' ', 'X', ' ', 'X', 'X', 'X', ' ', 'X', ' ', ' ', ' ', ' ', ' ', 'X', 'X', 'X', 'X', 'X', 'X'},
                    {'X', ' ', ' ', ' ', 'X', ' ', 'X', 'X', 'X', ' ', 'X', 'X', 'X', 'X', 'X', 'X', 'X', ' ', ' ', '*', '*', 'X'},
                    {'X', ' ', '#', ' ', ' ', '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '*', '*', 'X'},
                    {'X', 'X', 'X', 'X', 'X', ' ', 'X', 'X', 'X', 'X', ' ', 'X', 'P', 'X', 'X', 'X', 'X', ' ', ' ', '*', '*', 'X'},
                    {' ', ' ', ' ', ' ', 'X', ' ', ' ', ' ', ' ', ' ', ' ', 'X', 'X', 'X', ' ', ' ', 'X', 'X', 'X', 'X', 'X', 'X'},
                    {' ', ' ', ' ', ' ', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            },
            // 13
            {
                    {' ', ' ', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', ' ', ' '},
                    {' ', ' ', 'X', '#', '*', '#', 'X', '#', '*', '#', 'X', ' ', ' '},
                    {' ', ' ', 'X', '*', '#', '*', '#', '*', '#', '*', 'X', ' ', ' '},
                    {' ', ' ', 'X', '#', '*', '#', '*', '#', '*', '#', 'X', ' ', ' '},
                    {' ', ' ', 'X', '*', '#', '*', '#', '*', '#', '*', 'X', ' ', ' '},
                    {' ', ' ', 'X', '#', '*', '#', '*', '#', '*', '#', 'X', ' ', ' '},
                    {' ', ' ', 'X', 'X', 'X', ' ', ' ', ' ', 'X', 'X', 'X', ' ', ' '},
                    {' ', ' ', ' ', ' ', 'X', ' ', ' ', ' ', 'X', ' ', ' ', ' ', ' '},
                    {'X', 'X', 'X', 'X', 'X', 'X', ' ', 'X', 'X', 'X', 'X', 'X', 'X'},
                    {'X', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'X'},
                    {'X', ' ', '#', ' ', '#', ' ', '#', ' ', '#', ' ', '#', ' ', 'X'},
                    {'X', 'X', ' ', '#', ' ', '#', ' ', '#', ' ', '#', ' ', 'X', 'X'},
                    {' ', 'X', '#', ' ', '#', ' ', '#', ' ', '#', ' ', '#', 'X', ' '},
                    {' ', 'X', ' ', ' ', ' ', '#', 'P', '#', ' ', ' ', ' ', 'X', ' '},
                    {' ', 'X', ' ', ' ', 'X', 'X', 'X', 'X', 'X', ' ', ' ', 'X', ' '},
                    {' ', 'X', 'X', 'X', 'X', ' ', ' ', ' ', 'X', 'X', 'X', 'X', ' '}
            },
            {
                    {'X', 'X', 'X', 'X', 'X', 'X', ' ', ' ', 'X', 'X', 'X', ' '},
                    {'X', '*', '*', ' ', ' ', 'X', ' ', 'X', 'X', 'P', 'X', 'X'},
                    {'X', '*', '*', ' ', ' ', 'X', 'X', 'X', ' ', ' ', ' ', 'X'},
                    {'X', '*', '*', ' ', ' ', ' ', ' ', ' ', '#', '#', ' ', 'X'},
                    {'X', '*', '*', ' ', ' ', 'X', ' ', 'X', ' ', '#', ' ', 'X'},
                    {'X', '*', '*', 'X', 'X', 'X', ' ', 'X', ' ', '#', ' ', 'X'},
                    {'X', 'X', 'X', 'X', ' ', '#', ' ', 'X', '#', ' ', ' ', 'X'},
                    {' ', ' ', ' ', 'X', ' ', ' ', '#', 'X', ' ', '#', ' ', 'X'},
                    {' ', ' ', ' ', 'X', ' ', '#', ' ', 'X', '#', ' ', ' ', 'X'},
                    {' ', ' ', ' ', 'X', ' ', ' ', 'X', 'X', ' ', ' ', ' ', 'X'},
                    {' ', ' ', ' ', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X'}

            },



            {
                {'X','X','X','X','X','X','X','X','X','X','X','X','X','X','X','X'},
                {'X',' ',' ',' ',' ',' ','X',' ',' ',' ','X',' ',' ',' ',' ','X'},
                {'X',' ',' ','#',' ',' ','X',' ','#',' ','X',' ',' ',' ',' ','X'},
                {'X',' ',' ',' ',' ',' ','X',' ',' ',' ','X',' ',' ',' ',' ','X'},
                {'X',' ',' ','#',' ',' ','#','X',' ',' ',' ',' ',' ','*','*','X'},
                {'X',' ',' ',' ',' ',' ','X',' ',' ',' ','P',' ',' ','*','*','X'},
                {'X',' ',' ','#',' ',' ',' ',' ','X',' ',' ',' ',' ',' ','*','X'},
                {'X',' ',' ',' ',' ',' ',' ',' ','X',' ',' ',' ',' ',' ','*','X'},
                {'X','X','X','X','X','X','X','X','X','X','X','X','X','X','X','X'}
            },
            {
                    {'X','X','X','X','X','X'},
                    {'X',' ',' ',' ',' ','X'},
                    {'X',' ','#','P',' ','X'},
                    {'X',' ',' ','*',' ','X'},
                    {'X','X','X','X','X','X'}
            },
            {
                    {'X','X','X','X','X','X','X'},
                    {'X',' ',' ',' ',' ',' ','X'},
                    {'X',' ','#','P','#',' ','X'},
                    {'X',' ',' ','*','*',' ','X'},
                    {'X','X','X','X','X','X','X'}
            },
            {
                    {'X','X','X','X','X','X','X'},
                    {'X','P',' ',' ',' ',' ','X'},
                    {'X',' ','#','#',' ',' ','X'},
                    {'X',' ','X','*',' ','*','X'},
                    {'X',' ',' ',' ',' ',' ','X'},
                    {'X','X','X','X','X','X','X'}
            }
    };

    public static Coordinate getDimensions(int levelNum) throws Exception {
        if (levelNum >= levels.length)
            throw new Exception("Level isn't existed!");

        return new Coordinate(levels[levelNum].length, levels[levelNum][0].length);
    }

    public static HashSet<Coordinate> getWalls(int levelNum) throws Exception {
        if (levelNum >= levels.length)
            throw new Exception("Level isn't existed!");

        HashSet<Coordinate> walls = new HashSet<>();
        for (int i = 0; i < levels[levelNum].length; i++)
            for (int j = 0; j < levels[levelNum][i].length; j++)
                if (levels[levelNum][i][j] == 'X')
                    walls.add(new Coordinate(i, j));

        return walls;
    }

    public static Coordinate getPlayer(int levelNum) throws Exception {
        if (levelNum >= levels.length)
            throw new Exception("Level isn't existed!");
        int x = -1, y = -1;
        for (int i = 0; i < levels[levelNum].length; i++)
            for (int j = 0; j < levels[levelNum][i].length; j++)
                if (levels[levelNum][i][j] == 'P')
                {
                    x = i;
                    y = j;
                }

        if(x == -1 || y == -1)
            throw new Exception("There is no player!");

        return new Coordinate(x, y);
    }

    public static HashSet<Coordinate> getGoals(int levelNum) throws Exception {
        if (levelNum >= levels.length)
            throw new Exception("Level isn't existed!");
        HashSet<Coordinate> goals = new HashSet<>();

        for (int i = 0; i < levels[levelNum].length; i++)
            for (int j = 0; j < levels[levelNum][i].length; j++)
                if (levels[levelNum][i][j] == '*' || levels[levelNum][i][j] == '$')
                    goals.add(new Coordinate(i, j));

        if(goals.isEmpty())
            throw new Exception("Board has no goals!");
        return goals;
    }

    public static HashSet<Coordinate> getBoxes(int levelNum) throws Exception{
        if (levelNum >= levels.length)
            throw new Exception("Level isn't existed!");

        HashSet<Coordinate> boxes = new HashSet<>();
        for (int i = 0; i < levels[levelNum].length; i++)
            for (int j = 0; j < levels[levelNum][i].length; j++)
                if (levels[levelNum][i][j] == '#' || levels[levelNum][i][j] == '$')
                    boxes.add(new Coordinate(i, j));

        if(boxes.isEmpty())
            throw new Exception("Board has no boxes!");

        return boxes;
    }

    public static int getLevelCount() {
        return levels.length;
    }


}
