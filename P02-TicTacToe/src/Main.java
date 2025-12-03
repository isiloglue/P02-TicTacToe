
import processing.core.PApplet;

import java.io.File;

public class Main {
    public  static  void  main(String[]args){
        TicTacToeModel tictactoe=new TicTacToeModel();


        int GameSize= 600;
        var model=new TicTacToeModel();
        var controller=new TicController();
        var view =new TicView(GameSize,GameSize); 

        controller.setModel(model);
        controller.setView(view);
        view.setController(controller);

        //starts with the processing application
        PApplet.runSketch(new String[]{"TicView"},view);


    }

}
