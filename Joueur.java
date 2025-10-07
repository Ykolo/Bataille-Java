package bataille;

import java.util.ArrayList;

public class Joueur {
  private ArrayList<Carte> paquet;
  private int points;

  public Joueur() {
    this.paquet = new ArrayList<Carte>();
    this.points = 0;
  }

  public int getPoints() {
    return this.points;
  }

  public Carte tirerCarte() {
    int index = (int) (Math.random() * this.paquet.size());
    System.out.println(index);
    return this.paquet.get(index);
  }

  public void ajouterCarte(Carte carte) {
    this.paquet.add(carte);
  }
}
