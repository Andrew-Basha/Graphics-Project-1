import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class BrickLayer {

    private ArrayList<Brick> bricks = new ArrayList<Brick>();

    public BrickLayer() {
        ArrayList<String> fileData = getFileData("src/brick_layout");
        bricks = new ArrayList<Brick>();
        for (String line : fileData) {
            String[] points = line.split(",");
            int start = Integer.parseInt(points[0]);
            int end = Integer.parseInt(points[1]);
            Brick b = new Brick(start, end);
            bricks.add(b);
        }
    }

    public ArrayList<Brick> getBricks() {
        return bricks;
    }

    private static int brickLength(ArrayList<Brick> bricks) {
        int count = 0;
        for (int i = 0; i < bricks.size(); i++) {
            count += bricks.get(i).getEnd() - bricks.get(i).getStart();
        }
        return count;
    }

    public int getMaxEnd() {
        int max = 0;
        for (int i = 0; i < bricks.size(); i++){
            if (bricks.get(i).getEnd() > max) {
                max = bricks.get(i).getEnd();
            }
        }
        return max + 1;
    }

    public static void findHeight(ArrayList<Brick> bricks) {
        int maxHeight = 0;
        for (int i = 1; i < bricks.size(); i++) {
            int bestHeight = 1;
            for (int j = i - 1; j >= 0; j--) {
                if (bricks.get(i).getStart() <= bricks.get(j).getEnd() && bricks.get(i).getEnd() >= bricks.get(j).getStart() && bestHeight <= bricks.get(j).getHeight()) {
                    bestHeight = bricks.get(j).getHeight() + 1;
                }
            }
            bricks.get(i).setHeight(bestHeight);
        }
    }

    public static ArrayList<String> getFileData(String fileName) {
        File f = new File(fileName);
        Scanner s = null;
        try {
            s = new Scanner(f);
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found.");
            System.exit(1);
        }
        ArrayList<String> fileData = new ArrayList<String>();
        while (s.hasNextLine())
            fileData.add(s.nextLine());

        return fileData;
    }
}