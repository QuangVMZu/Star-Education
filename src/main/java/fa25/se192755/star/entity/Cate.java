package fa25.se192755.star.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Cate")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cate {
    @Id
    private Long id;
    @Column(name = "name", nullable = false)
    private String name;
}
