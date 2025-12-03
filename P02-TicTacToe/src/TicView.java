import processing.core.PApplet;
import processing.core.PImage;

import java.awt.*;

public class TicView extends PApplet implements View {
    float x, y;
    char[][] status = new char[3][3];
    PImage Image1;
    PImage Image2;
    private Controller controller;
    PImage Image3;
    public void keyPressed(){
        controller.userInputMenu(keyEvent.getKey());

    }

    public void drawGame(char[] status) {
        background(0,76,153);

        strokeWeight(3);
        stroke(238, 99, 99);
        //for(int b=0; b<3;b++) {
            float cellWidth = width / 3;
            float cellHeight = height / 3;

            // Yatay çizgileri çiz horizontal
            for (int i = 1; i < 3; i++) {
                line(0, i * cellHeight, width, i * cellHeight);
            }

            // Dikey çizgileri çiz verikal
            for (int i = 1; i < 3; i++) {
                line(i * cellWidth, 0, i * cellWidth, height);
            }
            // Oyun durumunu çiz
        //raw satir
        //col sutun
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    //char cellValue = status[row * 3 + col];
                    float x = col * cellWidth + cellWidth / 2;
                    float y = row * cellHeight + cellHeight / 2;



                    int a = controller.indexXY(x, y, width);
                    //x y hucrenin merekz koordiantlari
                    //mittelkoordinaten einer zelle


                    if (status[a] == 'X') {
                        image(Image1, col * (width / 3), row * (width / 3), width / 3, width / 3);
                    } else if (status[a] == 'O') {
                        image(Image2, col * (width / 3), row * (width / 3), width / 3, width / 3);
                    }

                    if (mousePressed) {
                        //b++;
                    }
                }
            }

        }



    public TicView(int height, int width) {
        setSize(width, height);
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }



    public void setup() {
        Image1 = loadImage("images/035.png");
        Image2 = loadImage("images/114.png");
        Image3=loadImage("images/TicTacToe_OG-logo.jpg");
        x = mouseX;
        y = mouseY;
    }



    public void draw() {
        controller.nextFrame();
    }

    public void locatorX() {
        x = 3 * (mouseX / (width / 3));
        y = 3 * (mouseY / (width / 3));
        image(Image1, x, y, 500, 500);
    }

    public void locatorY() {
        x = 3 * (mouseX / (width / 3));
        y = 3 * (mouseY / (width / 3));
        image(Image1, x, y, 500, 500);
    }


    public void drawBoard() {
    }
    public void settings() {
        size(600, 600);
    }
    void drawMarks() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                // İşareti çizme kodu buraya gelecek
            }
        }
    }



    public void drawGG(int player) {
        background(0);
        if (player == 1) {

            textSize(60);
            fill(255);
            text(("X ist gewonnen "), 140, 140);
        }
        if (player == 2) {
            textSize(60);
            fill(153, 51, 225);
            text(("O ist gewonnen "), 140, 140);
        }
        else if(player!=1 && player!=2) {
            textSize(60);
            fill(255);
            text(("unentschieden"), 140, 140);
        }

    }

    public void mousePressed() {
        controller.userInput(mouseX, mouseY, width);
    }
    public void taken() {
        text("The chosen fields are already taken", 600, 600);
    }
    public void validFields() {
        text("Valid fields are [0,8]", 600, 600);
    }

}