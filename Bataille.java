package bataille;

public class Bataille {
  public static void main(String[] args) {
    Joueur joueur1 = new Joueur();
    Carte carte1 = new Carte("carreau", "9");
    Carte carte2 = new Carte("pique", "A");
    System.out.println(carte1.getForce() + " " + carte2.getForce());
    joueur1.ajouterCarte(carte1);
    joueur1.ajouterCarte(carte2);
    Carte carteTirer = joueur1.tirerCarte();
    System.out.println(carteTirer.getValeur() + " " + carteTirer.getCouleur());
  }
}
