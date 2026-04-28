import java.awt.*;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import java.time.LocalTime;

public class DrawPanel extends JPanel implements MouseListener {

    // the "data model"
    private int[][] grid;
    static int i = 0;
    BrickLayer j = new BrickLayer();
    public DrawPanel() {
        this.addMouseListener(this);
        grid = new int[j.getBricks().size()][j.getMaxEnd()];
    }

    public void drawBrick(Brick brick) {
        for (int i = brick.getStart(); i <= brick.getEnd(); i++) {
            grid[j.getBricks().size() - brick.getHeight()][i] = 1;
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

    @Override
    public void mouseClicked(MouseEvent e) {
        if (i < j.getBricks().size()) {
            j.findHeight(j.getBricks());
            drawBrick(j.getBricks().get(i));
            i++;
        }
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