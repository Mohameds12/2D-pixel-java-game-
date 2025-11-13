
import javax.swing.JFrame;

public class GameCode{
    public static void main(String[] args){

        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Swrbi!");

        GamePanel game = new GamePanel();
        window.add(game);

        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        game.startGameThread();
    }
}