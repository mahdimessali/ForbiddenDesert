abstract public class Joueur {
    private int capaciteEau;
    private int eauActuelle
    private int x;
    private int y;
    private Carte carte;

    public Joueur(Carte carte){
        this.x=0;
        this.y=0;
        this.carte = carte;
    }
    public Joueur(int x, int y, int capaciteEau, Carte carte){
        this.x=x;
        this.y=y;
        this.capaciteEau = capaciteEau;
        this.carte = carte;
    }

    //getters
    public int getX() {
        return x;
    }
    public int getY(){
        return this.y;
    }
    public int getCapaciteEau(){
        return this.capaciteEau;
    }
    public int getEauActuelle(){
        return this.eauActuelle;
    }

    //settes
    public void setX(int x){
        this.x=x;
    }
    public void setY(int y){
        this.y = y;
    }
    public void setCapaciteEau(int newCapacite){
        this.capaciteEau = newCapacite;
    }
    public void setEauActuelle(int newniveau){
        this.eauActuelle = newniveau;
    }

    //methodes

    public void boire(int goutte){
        if(this.eauActuelle <  this.capaciteEau){
            this.eauActuelle += goutte;
            if(this.eauActuelle > this.capaciteEau ) {
                this.eauActuelle = this.capaciteEau;
            }
        }
    }

    public boolean seDeplacerADroite(){
        if(this.x < this.carte.getNbColonnes()) {
            this.x++;
            return true;
        }
        else{
            System.out.println("Deplacemnt A droite non possible");
            return false;
        }
    }

    public boolean seDeplacerAGauche(){
        if(this.x > 0){
            this.x -=1;
            return true;
        }
        else{
            System.out.println("Deplacement A Gauche impossible");
            return false;
        }
    }

    public boolean seDeplacerEnBas(){
        if(this.y < this.carte.getNbLignes()){
            this.y ++;
            return true;
        }
        else{
            System.out.println('Deplacmeent en Bas impossible ');
            return false;
        }
    }

    public boolean seDeplacerenHaut(){
        if(this.y > 0){
            this.y -=1;
            return true;
        }
        else{
            System.out.println("Deplacment nHaut impossible");
            return false;
        }
    }

    public void desabler(){
        Case c = this.carte.getCase(int x, int y);
        if(c.contienSable()){
            c.sable -=1;
        }else{
            //lever une excetion
        }
    }


}
