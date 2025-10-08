package bataille;

public class Bataille {
  public static void main(String[] args) {
    Carte[] paquet = Carte.paquet();
    // for (Carte carte : paquet) {
    // System.out.println(carte.getValeur() + " " + carte.getCouleur());
    // }
    Joueur joueur1 = new Joueur();
    Joueur joueur2 = new Joueur();
    Carte.distribuer(paquet, joueur1, joueur2);
    // for (Carte carte : joueur1.getPaquet()) {
    // System.out.println(carte.getValeur() + " " + carte.getCouleur());
    // }
    while (joueur1.getPaquet().size() > 0 && joueur2.getPaquet().size() > 0) {
      Carte carte1 = joueur1.tirerCarte();
      Carte carte2 = joueur2.tirerCarte();
      System.out
          .println("Carte du joueur 1: " + carte1.getValeur() + " " + carte1.getCouleur() + "  Carte du joueur 2: "
              + carte2.getValeur() + " " + carte2.getCouleur());
      if (carte1.getForce() > carte2.getForce()) {
        joueur1.ajouterPoints();
        joueur1.ajouterCarte(carte2);
        joueur2.enleverCarte(carte2);
        System.out.println("Joueur 1 : " + joueur1.getPoints());
      } else {
        joueur2.ajouterPoints();
        joueur2.ajouterCarte(carte1);
        joueur1.enleverCarte(carte1);
        System.out.println("Joueur 2 : " + joueur2.getPoints());
      }
    }
    System.out.println("Joueur 1 : " + joueur1.getPoints());
    System.out.println("Joueur 2 : " + joueur2.getPoints());
    if (joueur1.getPoints() > joueur2.getPoints()) {
      System.out.println("Joueur 1 gagne");
    } else {
      System.out.println("Joueur 2 gagne");
    }
    // for (Carte carte : joueur1.getPaquet()) {
    // System.out.println("Carte du joueur 1: " + carte.getValeur() + " " +
    // carte.getCouleur());
    // }
    // for (Carte carte : joueur2.getPaquet()) {
    // System.out.println("Carte du joueur 2: " + carte.getValeur() + " " +
    // carte.getCouleur());
    // }
  }
}
