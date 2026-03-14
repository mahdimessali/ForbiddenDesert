import java.util.ArrayList;

public class Case {
    private final int lig, col;
    private int sable;
    private Zone zone;
    public Case(int l, int c, Zone z) {
        this.lig = l;
        this.col = c;
        this.zone = z;
        this.sable = 0;
    }

    public Case(int l, int c, Zone z, int nbSable) {
        this.lig = l;
        this.col = c;
        this.zone = z;
        this.sable = nbSable;
    }

    public int getLig() { return lig; }

    public int getCol() { return col; }

    public int getSable() { return sable; }

    public void ajouteSable() { sable++; }

    public void retireSable() { sable--; }

    public Zone getZone() { return zone; }

    public void setZone(Zone zone) { this.zone = zone; }

    @Override
    public String toString() { return "Case{" +  "lig=" + getLig() + ", col=" + getCol() + ", zone=" + getZone() +'}'; }
}
