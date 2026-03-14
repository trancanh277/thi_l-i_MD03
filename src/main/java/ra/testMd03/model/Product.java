package ra.testMd03.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "products")
public class Product {
    @Id
    @Column(name = "product_id", length = 5)
    private String productId;
    @Column(name = "product_name", length = 100, nullable = false, unique = true)
    private String productName;
    @Column(name = "product_price", columnDefinition = "float check(product_price>0)")
    private float price;
    @Column(name = "product_title")
    private String title;
    @Column(name = "product_avatar")
    private String avatar;
    @Column(name = "product_created")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate created;
    @Column(name = "product_status", columnDefinition = "bit default (1)")
    private Boolean productStatus;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "catalog_id", referencedColumnName = "catalog_id")
    private Categories catalog;


}
