public class TicController implements Controller {
    private TicTacToeModel model;
    private View view;

    public TicController() {
    }

    public void setModel(TicTacToeModel model) {
        this.model = model;
    }

    public void setView(View view) {
        this.view = view;
    }

    public void userInput(int x, int y, int size) {
        try {
            model.move(indexXY(x,y,size));
        }catch (Exception e){
            view.drawGame(model.getBoard());
        }
    }
    public int indexXY(float x, float y, int size) {
        int cellSize = size / 3;
        int rowIndex = (int)(y / cellSize);
        int colIndex = (int)(x / cellSize);
        return rowIndex * 3 + colIndex;
    }
    public void userInputMenu(char h){
        if(h=='m'){
            model.newGame();
            view.drawGame(model.getGameState());

        }
    }


    public void nextFrame() {
        if (!model.isGameOver()) {
            view.drawGame(model.getGameState());
        } else if (model.hasPlayer1Won()) {
            view.drawGG(1);
        } else if (model.hasPlayer2Won()) {
            view.drawGG(2);
        }
        else{
            view.drawGG(3);
        }


        }


    }
