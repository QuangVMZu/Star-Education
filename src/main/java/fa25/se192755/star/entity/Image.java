package fa25.se192755.star.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "image")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "url")
    private String url;
    @Column(name = "description")
    private String description;

    @ManyToOne
    @JoinColumn(name = "cate_id") // FK tới bảng Cate
    private Cate cate;
}
