package tp5;

public class TestAbonnements {
	    public static void main(String[] args) {

	        Abonnement[] tab = new Abonnement[3];

	        tab[0] = new AbonnementVideo("Netflix", 100, 4, true, true);
	        tab[1] = new AbonnementMusique("Spotify", 50, 2, 25, true);
	        tab[2] = new AbonnementJeux("GamePass", 80, 1, 60, 50);

	        for (Abonnement a : tab) {
	            a.afficherInfos();
	            System.out.println("Cout mensuel: " + a.calculerCoutMensuel());
	            System.out.println("Score: " + a.calculerScoreSatisfaction());
	            System.out.println("---------------------");
	        }

	        // Test réduction
	        Reducible r = (Reducible) tab[0];
	        System.out.println("Prix après réduction 20%: " + r.appliquerReduction(20));
	        System.out.println("Prix après réduction 50%: " + r.appliquerReduction(50));
	    }
	}