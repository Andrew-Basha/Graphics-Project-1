import java.awt.*;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import java.util.ArrayList;

public class DrawPanel extends JPanel implements MouseListener {

    // the "data model"
    private int[][] grid;
    static int i = 0;
    BrickLayer j = new BrickLayer();
    int k = 0;
    public DrawPanel() {
        this.addMouseListener(this);
        grid = new int[j.getBricks().size()][j.getMaxEnd()];
    }

    public void drawBrickAtHeight(Brick brick, int height) {
        for (int i = brick.getStart(); i <= brick.getEnd(); i++) {
            grid[height][i] = 1;
        }
    }

    public void clearBrickAtHeight(Brick brick, int height) {
        for (int i = brick.getStart(); i <= brick.getEnd(); i++) {
            grid[height][i] = 0;
        }

    }

    public void drawFallingBrick(ArrayList<Brick> list, int brickNum, int height){
        drawBrickAtHeight(list.get(brickNum), height);
        height += brickNum;
        for (int i = 0; i < brickNum; i++) {
            if (grid.length - list.get(i).getHeight() >= height) {
                drawBrickAtHeight(list.get(i), height);
                height--;
                clearBrickAtHeight(list.get(i), height);
            } else {
                height--;
            }
        }
    }

    public void drawFallingBrick(ArrayList<Brick> list, int height){
        height += list.size();
        for (int i = 0; i < list.size(); i++) {
            if (grid.length - list.get(i).getHeight() >= height) {
                drawBrickAtHeight(list.get(i), height);
                height--;
                clearBrickAtHeight(list.get(i), height);
            } else {
                height--;
            }
        }
    }

    // defines my "data view"
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int x = 10;
        int y = 10;
        for (int r = 0; r < j.getBricks().size(); r++) {
            for (int c = 0; c < j.getMaxEnd(); c++) {
                // if the grid is set to 1 at this spot, color it red
                // otherwise, don't fill it
                g.drawRect(x, y, 20, 20);
                if (grid[r][c] == 1) {
                    Graphics2D g2 = (Graphics2D)g;
                    g2.setColor(Color.RED);
                    g2.fillRect(x, y, 20, 20);
                    g2.setColor(Color.BLACK);

                }
                x += 24;
            }
            x = 10;
            y += 24;
        }
    }

    public void bricks() {
        if (i < j.getBricks().size()) {
            j.findHeight(j.getBricks());
            drawFallingBrick(j.getBricks(), i, 0);
            i++;
        } else {
            drawFallingBrick(j.getBricks(), k);
            k++;
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}