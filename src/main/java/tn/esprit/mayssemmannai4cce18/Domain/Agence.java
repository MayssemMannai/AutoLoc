package tn.esprit.mayssemmannai4cce18.Domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "agence")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Agence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long idAgence;
    private String nom;
    private String ville;
    private String adresse;
    private String telephone;

    @OneToMany(cascade = CascadeType.REMOVE, mappedBy = "agence", fetch = FetchType.EAGER)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private List<Employe> employes;

    @OneToMany(cascade = CascadeType.REMOVE, mappedBy = "agence", fetch = FetchType.EAGER)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private List<Vehicule> vehicules;
}
