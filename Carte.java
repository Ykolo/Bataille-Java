package bataille;

import java.util.Arrays;

public class Carte {
  private String couleur;
  private String valeur;
  private int force;

  public static String[] couleurs = { "carreau", "coeur", "pique", "trefle" };
  public static String[] valeurs = { "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A" };

  public Carte(String couleur, String valeur) {
    this.couleur = couleur;
    this.valeur = valeur;
    this.force = Arrays.asList(Carte.valeurs).indexOf(valeur);
  }

  public String getCouleur() {
    return this.couleur;
  }

  public String getValeur() {
    return this.valeur;
  }

  public int getForce() {
    return this.force + 2;
  }

  public Carte[] paquet() {
    Carte[] paquet = new Carte[Carte.valeurs.length * Carte.couleurs.length];
    int index = 0;
    for (String couleur : Carte.couleurs) {
      for (String valeur : Carte.valeurs) {
        paquet[index] = new Carte(couleur, valeur);
        index++;
      }
    }
    return paquet;
  }

}