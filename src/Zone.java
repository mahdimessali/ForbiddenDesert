public enum Zone {
    neutre,
    oeil,
    crash,
    decollage,
    oasis,
    pieceMachine,
    tunnel;

    public String nomZone() {
        switch (this) {
            case neutre -> {return "Au plein milieu du désert...";}
            case oeil -> {return "Au coeur de l'oeil de la TEMPEEETTTTE !!!";}
            case crash -> {return "Lieu du crash";}
            case decollage -> {return "Zone de décollage";}
            case oasis -> {return "Oasis sous les pieds de quoi pouvoir faire trempête";}
            case pieceMachine -> {return "Une pièce de la machine volante se trouve pas loin...";}
            case tunnel -> {return "Tunnel soutterain";}
            default -> {return "zone non identifié (ERREUR)";}
        }
    }
    @Override
    public String toString() { return nomZone(); }
}
