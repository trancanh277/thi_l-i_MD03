package ra.testMd03.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "categories")
public class Categories {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "catalog_id")
    private int catalogId;
    @Column(name = "catalog_name", length = 100, nullable = false, unique = true)
    private String catalogName;
    @Column(name = "description", length = 255)
    private String description;
    @Column(name = "category_status", columnDefinition = "bit default 1")
    private Boolean status;
    @OneToMany(mappedBy = "catalog", fetch = FetchType.LAZY)
    private List<Product> listProducts = new ArrayList<>();


}
