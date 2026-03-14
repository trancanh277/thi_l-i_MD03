package ra.testMd03.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.testMd03.dto.ProductDTO;
import ra.testMd03.dto.ProductUpdateDTO;
import ra.testMd03.model.Categories;
import ra.testMd03.service.CategoriesService;
import ra.testMd03.service.ProductService;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private CategoriesService categoriesService;

    @GetMapping("/findAll")
    public String findAllProducts(Model model) {
        model.addAttribute("listProducts", productService.findAll());
        return "products";
    }

    @GetMapping("/initCreate")
    public String initCreateProduct(Model model) {
        List<Categories> listCategories = categoriesService.findAll();
        model.addAttribute("productDto", new ProductDTO());
        model.addAttribute("listCategories", listCategories);
        return "newProduct";
    }

    @PostMapping("/create")
    public String createProduct(@Valid @ModelAttribute("productDto") ProductDTO productDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "newProduct";
        }
        boolean result = productService.add(productDto);
        if (result) {
            return "redirect:findAll";
        }
        return "error";
    }

    @GetMapping("/initUpdate")
    public String initUpdateProduct(Model model, String productId) {
        ProductUpdateDTO productUpdateDTO = productService.findById(productId);
        model.addAttribute("productUpdateDTO", productUpdateDTO);
        model.addAttribute("listCategories", categoriesService.findAll());
        return "updateProduct";
    }

    @PostMapping("/update")
    public String updateProduct(@Valid @ModelAttribute("productUpdateDTO") ProductUpdateDTO productUpdateDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "updateProduct";
        }
        boolean result = productService.update(productUpdateDTO);
        if (result) {
            return "redirect:findAll";
        }
        return "error";
    }

    @GetMapping("/delete")
    public String deleteProduct(String productId) {
        boolean result = productService.deleteById(productId);
        if (result) {
            return "redirect:findAll";
        }
        return "error";
    }
}
