package sn.javafx_diti4_2026.Entity;

import javax.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "typeassurance")
public class TypeAssurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String label;

    @OneToMany
    List<Assurance> assurances;

    // Constructeurs
    public TypeAssurance() {
    }

    public TypeAssurance(String label) {
        this.label = label;
    }

    // toString pour affichage dans le ComboBox
    @Override
    public String toString() {
        return label;
    }


}