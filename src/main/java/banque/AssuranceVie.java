package banque;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("ASSURANCE_VIE")
public class AssuranceVie extends Compte {
    private java.time.LocalDate dateFin;
    private double taux;
    // getters/setters
}