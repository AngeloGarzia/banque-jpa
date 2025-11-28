package banque;
import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "BANQUE")
public class Banque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NOM")
    private String nom;

    @OneToMany(mappedBy = "banque")
    private List<Compte> comptes;

    // Constructeurs, getters/setters
}