package ma.personne.bean;

import ma.personne.Personne;

public class Developpeur extends Personne {
	public Developpeur(String nom, double salaire) {
		super(nom, salaire);
	}

	@Override
	public double calculerSalaire() {
		return salaire * 1.10;
	}

}
