import java.util.Random;

public class Case {
    private final int lig, col;
    private int sable;
    private Zone zone;
    private boolean exploree;
    private Piece piece;
    private boolean mirage = false;
    private boolean tunnelLie = false;

    public Case(int l, int c, Zone z) {
        this.lig = l;
        this.col = c;
        this.zone = z;
        this.sable = 0;
        this.exploree = false;
    }

    public int getLig() { return lig; }
    public int getCol() { return col; }
    public int getSable() { return sable; }
    public boolean estTunnel() {
        return zone == Zone.tunnel;
    }

    public void ajouteSable() { sable++; }

    public void retireSable() {
        if (sable > 0) {
            sable--;
        }
    }

    public boolean estBloquee() {
        return sable >= 2 || zone == Zone.oeil;
    }

    public Zone getZone() { return zone; }

    @Override
    public String toString() {
        return "Case (" + lig + "," + col + ") [" + zone + "] sable=" + sable;
    }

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

    public void setMirage(boolean b) {
        this.mirage = b;
    }

    public boolean estMirage() {
        return mirage;
    }

    public void explorer() {
        this.exploree = true;

        if (zone == Zone.oasis && !mirage) {
            mirage = false;
        }
    }
    public void setZone(Zone z) {
        this.zone = z;
    }
}