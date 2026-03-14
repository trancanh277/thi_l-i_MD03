package ra.testMd03.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;
import ra.testMd03.model.Categories;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ProductUpdateDTO {
    @NotBlank(message = "Product Id is required")
    private String productId;
    @NotBlank(message = "Product Name is required")
    private String productName;
    @Min(value = 0, message = "more than 0")
    private float price;
    @Size(min = 6, max = 30, message = "Product Title must be between 6 and 30 characters")
    private String title;
    private MultipartFile imageFile;
    private String imageUrloriginal;
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate created;
    private Categories catalog;
}
