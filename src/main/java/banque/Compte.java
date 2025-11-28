package banque;
import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "COMPTE")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "TYPE_COMPTE")
public abstract class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NUMERO", unique = true, length = 20)
    private String numero;

    @Column(name = "SOLDE")
    private Double solde;

    @ManyToOne
    @JoinColumn(name = "ID_CLIENT")
    private Client client;

    @OneToMany(mappedBy = "compte")
    private List<Operation> operations;

    // Constructeurs, getters/setter


    public Compte() {
    }
}