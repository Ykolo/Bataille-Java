package bataille;

public class Carte {
  private String couleur;
  private String valeur;

  public static String[] couleurs = { "carreau", "coeur", "pique", "trefle" };
  public static String[] valeurs = { "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A" };

  public Carte(String couleur, String valeur) {
    this.couleur = couleur;
    this.valeur = valeur;
  }

  public String getCouleur() {
    return this.couleur;
  }

  public String getValeur() {
    return this.valeur;
  }

}