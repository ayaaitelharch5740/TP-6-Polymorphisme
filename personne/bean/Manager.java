package ma.personne.bean;

import ma.personne.Personne;

public class Manager extends Personne {
	public Manager(String nom, double salaire) {
		super(nom, salaire);
	}

	@Override
	public double calculerSalaire() {
		return salaire * 1.30;
	}

}
