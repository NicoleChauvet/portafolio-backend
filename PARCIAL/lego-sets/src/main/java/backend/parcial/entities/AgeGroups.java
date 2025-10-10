package backend.parcial.entities;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.OneToMany;
import jakarta.persistence.FetchType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;


// de JPA
@Entity
@Table(name = "AGE_GROUPS")
// de lombok
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgeGroups {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @SequenceGenerator(name = "SEQ_AGE_GROUP_ID", // Nombre lógico del generador
            sequenceName = "SEQ_AGE_GROUP_ID", // Nombre real de la secuencia en la BD
            allocationSize = 1 // Debe coincidir con el INCREMENT BY del script
    )
    private int id;

    @Column(name = "CODE", nullable = false, length = 16, unique = true)
    private String code;

    @OneToMany(mappedBy = "ageGroupId", fetch = FetchType.LAZY)
    @Builder.Default
    private Set<LegoSets> legoSets = new HashSet<>();

    public boolean matchesAge(int age) {
        // El DDL define AGE_GROUPS con un campo CODE que puede tomar alguno de los siguientes formatos:
        // [num] (ej. 12) → intervalo cerrado en un único valor (min = max = 12).
        // [num-num] (ej. 6-12) → intervalo cerrado entre min y max.
        // [num+] (ej. 13+) → intervalo abierto superior: min = 13, max = null.
        if (code.endsWith("+")) {
            int min = Integer.parseInt(code.substring(0, code.length() - 1));
            return age >= min;
        } else if (code.contains("-")) {
            String[] parts = code.split("-");
            int min = Integer.parseInt(parts[0]);
            int max = Integer.parseInt(parts[1]);
            return age >= min && age <= max;
        } else {
            int exactAge = Integer.parseInt(code);
            return age == exactAge;
        }
    }


}
