public interface View {
    void drawGame(char[]status);

    void validFields();
    void taken();
    void drawBoard();
    void locatorX();
    void locatorY();
    void mousePressed();
    void drawGG(int player);
}
