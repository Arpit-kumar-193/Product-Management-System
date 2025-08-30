package in.ashokIt.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokIt.user.Product;
import in.ashokIt.repo.ProductRepo;

@Controller
public class ProductController {
	
	@Autowired
	ProductRepo prepo;
	
	@GetMapping("/edit")
	public String editProduct(@RequestParam("pid") Integer id,Model model)
	{
		Optional<Product> op=prepo.findById(id);
		if(op.isPresent()) {
			Product p = op.get();
			model.addAttribute("product", p);
		}
		return "index";
	}
	
	
	
	@GetMapping("/delete")
	public String deleteProduct(@RequestParam("pid") Integer id,Model model)
	{
		prepo.deleteById(id);
		model.addAttribute("msg", "product deleted");
		model.addAttribute("products", prepo.findAll());
		return "data";
	}
	
	
	@GetMapping("/products")
	public String getAllProduct(Model model)
	{
		List<Product> list = prepo.findAll();
		model.addAttribute("products", list);
		return "data";
	}
	
	
	
	@PostMapping("/product")
	public String saveProduct(@Validated  @ModelAttribute("product") Product p,BindingResult result,Model model)
	{
		if(result.hasErrors()) {
			return "index";
		}
		
		p=prepo.save(p);
		if(p.getPid()!=null) {
			model.addAttribute("msg", "product saved");
		}
		return "index";
	}
	
	
	@GetMapping("/")
	public String loadForm(Model model)
	{
		model.addAttribute("product", new Product());
		return "index";
	}
	
	@GetMapping("/403")
	public String error403() {
		return "403";
	}
}
