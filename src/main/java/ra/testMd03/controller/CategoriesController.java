package ra.testMd03.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ra.testMd03.model.Categories;
import ra.testMd03.service.CategoriesService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoriesController {
    @Autowired
    private CategoriesService categoriesService;
    private static final int SIZE = 3;

    public List<Integer> getPages(){
        int totalPages = (int) Math.ceil((double) categoriesService.findAll().size() / SIZE);
        List<Integer> listPage = new ArrayList<>();
        for (int i = 1; i <= totalPages; i++) {
            listPage.add(i);
        }
        return listPage;
    }
    @GetMapping
    public String redirectToFindAll(){
        return "redirect:/categories/findAll?page=1";
    }

    @GetMapping("/findAll")
    public String findAllCategories(Model model, @RequestParam(defaultValue = "1") int page) {
        List<Categories> listCategories = categoriesService.findByPage(page, SIZE);
        model.addAttribute("listCategories", listCategories);
        model.addAttribute("listPages", getPages());
        return "categories";
    }



    @GetMapping("initCreate")
    public String initCreateCatalog(Model model) {
        Categories catalog = new Categories();
        model.addAttribute("catalog", catalog);
        return "newCatalog";
    }

    @PostMapping("create")
    public String createCatalog(Categories catalog) {
        boolean result = categoriesService.create(catalog);
        if (result) {
            return "redirect:findAll";
        } else {
            return "error";
        }
    }

}
