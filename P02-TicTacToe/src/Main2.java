import processing.core.PApplet;
import processing.core.PApplet;

import java.io.File;
public class Main2 {

        public  static  void  main(String[]args){

            int GameSize= 200;
            var model=new TicTacToeModel();
            var controller=new TicController();
            var view =new View2();

            controller.setModel(model);
            controller.setView(view);
            view.setController(controller);

            //starts with the processing application
            PApplet.runSketch(new String[]{"View2"},view);


        }

    }


