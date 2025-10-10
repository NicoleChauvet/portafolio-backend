package backend.parcial.entities;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

// de JPA
@Entity
@Table(name = "THEMES")

// de lombok
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Themes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @SequenceGenerator(name = "SEQ_THEME_ID", // Nombre lógico del generador
            sequenceName = "SEQ_THEME_ID", // Nombre real de la secuencia en la BD
            allocationSize = 1 // Debe coincidir con el INCREMENT BY del script
    )
    private int id;

    @Column(name = "NAME", nullable = false, length = 120, unique = true)
    private String name;

    @OneToMany(mappedBy = "themeId", fetch = FetchType.LAZY)
    @Builder.Default
    private Set<LegoSets> legoSets = new HashSet<>();
    
}
