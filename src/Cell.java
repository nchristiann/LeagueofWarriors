public class Cell {
    public CellEntityType type;
    public int x;
    public int y;
    boolean isVisited;

    public Cell(int x, int y){
        this.x = x;
        this.y = y;
        this.type = CellEntityType.VOID;
        this.isVisited = false;
    }

    public CellEntityType getType(){
        return type;
    }

    public void setType(CellEntityType type){
        this.type = type;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }
}
