package banque;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "TYPE_OPERATION")

public abstract class Operation {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private LocalDateTime date;
        private double montant;
        private String motif;

        @ManyToOne
        @JoinColumn(name = "ID_COMPTE")
        private Compte compte;

        public Operation() {
        }

        // getters/setters
    }

