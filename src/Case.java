public class Case {
    private final int lig, col;
    private int sable;
    private Zone zone;

    private boolean exploree = false;
    private boolean mirage = false;

    private Piece piece;

    public Case(int l, int c, Zone z) {
        this.lig = l;
        this.col = c;
        this.zone = z;
        this.sable = 0;
    }

    public int getLig() { return lig; }
    public int getCol() { return col; }

    public int getSable() { return sable; }

    public void ajouteSable() { sable++; }

    public void retireSable() {
        if (sable > 0) sable--;
    }

    public boolean estBloquee() {
        return sable >= 2 || zone == Zone.oeil;
    }

    public Zone getZone() { return zone; }

    public void setZone(Zone z) { this.zone = z; }

    // ---------------- PIECES ----------------

    public boolean aPiece() {
        return piece != null;
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece p) {
        this.piece = p;
    }

    public void ramasserPiece() {
        this.piece = null;
    }

    // ---------------- EXPLORATION ----------------

    public boolean estExploree() {
        return exploree;
    }

    public void explorer() {
        if (exploree) return;
        exploree = true;
    }

    public boolean estMirage() {
        return mirage;
    }

    public void setMirage(boolean m) {
        this.mirage = m;
    }
}