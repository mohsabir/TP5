package tp5;

public class AbonnementJeux extends Abonnement {
    private int nbJeuxInclus;
    private int heuresJeu;

    public AbonnementJeux(String nom, double prixBase, int nbProfils,
                          int nbJeuxInclus, int heuresJeu) {
        super(nom, prixBase, nbProfils);
        this.nbJeuxInclus = nbJeuxInclus;
        this.heuresJeu = heuresJeu;
    }

    @Override
    public double calculerCoutMensuel() {
        double total = getPrixBase();

        if (nbJeuxInclus > 50) total += 25;
        if (heuresJeu > 40) total += 15;

        return total;
    }

    @Override
    public int calculerScoreSatisfaction() {
        int score = 40;

        if (nbJeuxInclus >= 30) score += 20;
        if (heuresJeu >= 20) score += 20;
        if (getNbProfils() >= 2) score += 10;

        return Math.min(score, 100);
    }
}