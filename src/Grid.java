import java.util.ArrayList;
import java.util.Random;

public class Grid extends ArrayList<ArrayList<Cell>> {
    private int width;
    private int height;
    public int MAX_SIZE = 10;
    public Cell characterCell;

    private Grid(int width, int height) {
        this.width = width;
        this.height = height;
        initGrid();
    }

    private void initGrid(){
        for (int i = 0; i < width; i++) {
            ArrayList<Cell> row = new ArrayList<>();
            for (int j = 0; j < height; j++) {
                Cell newCell = new Cell(i, j);
                row.add(newCell);
            }
            this.add(row);
        }
    }

    public static Grid generateMap(int width, int height) {
        Grid grid = new Grid(width, height);
        Random random = new Random();

        if (width <= 0 || width > 10 || height <= 0 || height > 10) {
            throw new IllegalArgumentException("Grid dimensions must be between 1 and 10");
        }

        int sanctuaries = random.nextInt(2,4);

        for(int i = 0; i < sanctuaries; i++) {
            int x = random.nextInt(0, width);
            int y = random.nextInt(0, height);
            if(grid.get(x).get(y).getType() == CellEntityType.VOID)
                grid.get(x).get(y).setType(CellEntityType.SANCTUARY);
            else
                i--;
        }
        int enemies = random.nextInt(4,7);

        for(int i = 0; i < enemies; i++) {
            int x = random.nextInt(0, width);
            int y = random.nextInt(0, height);
            if(grid.get(x).get(y).getType() == CellEntityType.VOID)
                grid.get(x).get(y).setType(CellEntityType.ENEMY);
            else
                i--;
        }

        int portalX, portalY;
        do {
            portalX = random.nextInt(0, width);
            portalY = random.nextInt(0, height);
        } while (grid.get(portalX).get(portalY).getType() != CellEntityType.VOID);
        grid.get(portalX).get(portalY).setType(CellEntityType.PORTAL);

        int playerX, playerY;
        do {
            playerX = random.nextInt(0, width);
            playerY = random.nextInt(0, height);
        } while (grid.get(playerX).get(playerY).getType() != CellEntityType.VOID);
        grid.get(playerX).get(playerY).setType(CellEntityType.PLAYER);

        grid.setPlayerCell(playerX, playerY);

        return grid;
    }

    public static Grid generateTestMap(){
        Grid grid = new Grid(5, 5);
        grid.get(0).get(0).setType(CellEntityType.PLAYER);
        grid.setPlayerCell(0, 0);
        grid.get(0).get(3).setType(CellEntityType.SANCTUARY);
        grid.get(1).get(3).setType(CellEntityType.SANCTUARY);
        grid.get(2).get(0).setType(CellEntityType.SANCTUARY);
        grid.get(4).get(4).setType(CellEntityType.PORTAL);
        grid.get(3).get(4).setType(CellEntityType.ENEMY);

        return grid;
    }

    private void setPlayerCell(int x, int y){
        characterCell = this.get(x).get(y);
        characterCell.type = CellEntityType.PLAYER;
        characterCell.isVisited = true;
    }

    public boolean goWest() throws InvalidMoveException {
        if(characterCell.y > 0){
            Cell targetCell = this.get(characterCell.x).get((characterCell.y)-1);
            return moveCharacter(targetCell);
        }
        else
            throw new InvalidMoveException("Invalid move, cannot move west");
    }

    public boolean goEast() throws InvalidMoveException {
        if(characterCell.y < height - 1){
            Cell targetCell = this.get(characterCell.x).get(characterCell.y + 1);
            return moveCharacter(targetCell);
        }
        else
            throw new InvalidMoveException("Invalid move, cannot move east");
    }

    public boolean goSouth() throws InvalidMoveException {
        if(characterCell.x < width - 1){
            Cell targetCell = this.get(characterCell.x + 1).get(characterCell.y);
            return moveCharacter(targetCell);
        }
        else
            throw new InvalidMoveException("Invalid move, cannot move south");
    }

    public boolean goNorth() throws InvalidMoveException {
        if(characterCell.x > 0){
            Cell targetCell = this.get(characterCell.x - 1).get(characterCell.y);
            return moveCharacter(targetCell);
        }
        else
            throw new InvalidMoveException("Invalid move, cannot move north");
    }

    public boolean moveCharacter(Cell targetCell) {
        targetCell.isVisited = true;
        characterCell.setType(CellEntityType.VOID);
        characterCell = this.get(targetCell.x).get(targetCell.y);
        characterCell.setType(CellEntityType.PLAYER);
        return true;
    }

    public void printGridExposed(Grid grid) {
        for (ArrayList<Cell> row : grid) {
            for (Cell cell : row) {
                switch (cell.getType()) {
                    case PLAYER:
                        System.out.print("P ");
                        break;
                    case SANCTUARY:
                        System.out.print("S ");
                        break;
                    case ENEMY:
                        System.out.print("E ");
                        break;
                    case PORTAL:
                        System.out.print("O ");
                        break;
                    case VOID:
                        System.out.print("N ");
                        break;
                    default:
                        System.out.print(". ");
                        break;
                }
            }
            System.out.println();
        }
    }

    public void printGrid() {
        for (ArrayList<Cell> row : this) {
            for (Cell cell : row) {
                if (cell.getType() == CellEntityType.PLAYER) {
                    System.out.print("P ");
                } else if (cell.isVisited) {
                    System.out.print("V ");
                } else {
                    System.out.print("N ");
                }
            }
            System.out.println();
        }
    }

    public Cell getCharacterCell() {
        return characterCell;
    }

    public int getWidth(){
        return this.width;
    }

    public void reloadGrid(int width, int height){
        this.clear();
        Grid newGrid = Grid.generateMap(width, height);
        this.addAll(newGrid);
        this.width = width;
        this.height = height;
        this.characterCell = newGrid.getCharacterCell();
    }
}
