package banque;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("LIVRET_A")
public class LivretA extends Compte {
    private double taux;


    // getters/setters
}