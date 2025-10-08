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
    for (Carte carte : joueur1.getPaquet()) {
      System.out.println(carte.getValeur() + " " + carte.getCouleur());
    }
  }
}
