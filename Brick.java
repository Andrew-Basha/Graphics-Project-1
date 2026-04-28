public class Brick {
    private int start;
    private int end;
    private int height;

    public Brick(int start, int end) {
        this.start = start;
        this.end = end;
        this.height = 1;
    }

    public int getStart() {
        return start;
    }

    public void setStart(int start) {
        this.start = start;
    }

    public int getEnd() {
        return end;
    }

    public void setEnd(int end) {
        this.end = end;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String toString() {
        return "Start: " + start + " --- End: " + end;
    }
}