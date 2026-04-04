package com.example.sdiaensetspringmvc.web;

import com.example.sdiaensetspringmvc.entities.Product;
import com.example.sdiaensetspringmvc.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {
    @Autowired private ProductRepository productRepository;

    @GetMapping("/user/index")
    public String index(Model model,
                        @RequestParam(name = "page", defaultValue = "0") int p,
                        @RequestParam(name = "size", defaultValue = "5") int s,
                        @RequestParam(name = "keyword", defaultValue = "") String kw) {
        Page<Product> pageProducts = productRepository.findByNameContains(kw, PageRequest.of(p, s));
        model.addAttribute("productList", pageProducts.getContent());
        model.addAttribute("pages", new int[pageProducts.getTotalPages()]);
        model.addAttribute("currentPage", p);
        model.addAttribute("keyword", kw);
        return "products";
    }

    @GetMapping("/admin/delete")
    public String delete(Long id, String keyword, int page) {
        productRepository.deleteById(id);
        return "redirect:/user/index?page="+page+"&keyword="+keyword;
    }

    @GetMapping("/admin/formProduct")
    public String formProduct(Model model) {
        model.addAttribute("product", new Product());
        return "formProduct";
    }

    @PostMapping("/admin/save")
    public String save(Model model, @Valid Product product, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) return "formProduct"; // Retourne au formulaire si erreurs
        productRepository.save(product);
        return "redirect:/user/index";
    }

    @GetMapping("/notAuthorized")
    public String notAuthorized() {
        return "notAuthorized";
    }
}
