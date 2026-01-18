import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception{
        System.out.println("#################### Sokoban Game ####################");
        System.out.println("Choose level :");
        for (int i = 0; i < Level.getLevelCount(); i++)
            System.out.println("#" + (i + 1));
        Scanner input = new Scanner(System.in);
        int levelNum = input.nextInt();
        Game game = new Game(levelNum);

        System.out.println("Choose mode:\n" +
                "1. Play\n" +
                "2. Solve with AI");
        int mode = input.nextInt();
        if(mode == 1)
            game.play();
        else if (mode == 2)
            game.solve();
        else
            throw new RuntimeException("Invalid input!");
    }
}