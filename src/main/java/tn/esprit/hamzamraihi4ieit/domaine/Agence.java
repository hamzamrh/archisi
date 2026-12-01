package tn.esprit.hamzamraihi4ieit.domaine;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Agence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idAgence ;
    private String nomAgence ;
    private String ville ;
    private String adresse ;
    private String telephone ;

    @OneToMany(mappedBy = "agence", fetch = FetchType.LAZY)
    @JsonIgnore
    @ToString.Exclude
    @Builder.Default
    private List<Employee> employes = new ArrayList<>();

    @OneToMany(mappedBy = "agence", fetch = FetchType.LAZY)
    @JsonIgnore
    @ToString.Exclude
    @Builder.Default
    private List<vehicule> vehicules = new ArrayList<>();

    // methode de synchronisation : met a jour les deux cotes de l'association Agence <-> vehicule
    public void addVehicule(vehicule vehicule) {
        vehicules.add(vehicule);
        vehicule.setAgence(this);
    }
}
