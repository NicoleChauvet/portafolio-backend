package backend.parcial.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.ForeignKey;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;
import java.math.BigDecimal;

// de JPA
@Entity
@Table(name = "LEGO_SETS")
// de lombok
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegoSets {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @SequenceGenerator(name = "SEQ_LEGO_SET_ID", // Nombre lógico del generador
            sequenceName = "SEQ_LEGO_SET_ID", // Nombre real de la secuencia en la BD
            allocationSize = 1 // Debe coincidir con el INCREMENT BY del script
    )
    private int id;

    @Column(name = "PROD_ID", nullable = false)
    private int prodId;

    @Column(name = "SET_NAME", nullable = false, length = 200)
    private String setName;

    @Column(name = "PROD_DESC", length = 2048)
    private String prodDesc;

    @Column(name = "REVIEW_DIFFICULTY", length = 32)
    private String reviewDifficulty;

    @Column(name = "PIECE_COUNT")
    private Integer pieceCount;

    @Column(name = "STAR_RATING", precision = 3, scale = 1)
    private BigDecimal starRating;

    @Column(name = "LIST_PRICE", precision = 10, scale = 2)
    private BigDecimal listPrice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "THEME_ID", referencedColumnName = "ID", foreignKey = @ForeignKey(name = "FK_LEGO_SET_THEME"))
    private Themes theme;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AGE_GROUP_ID", referencedColumnName = "ID", foreignKey = @ForeignKey(name = "FK_LEGO_SET_AGE_GROUP"))
    private AgeGroups ageGroup;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID", referencedColumnName = "ID", foreignKey = @ForeignKey(name = "FK_LEGO_SET_COUNTRY"))
    private Countries country;

}

