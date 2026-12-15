package com.response.demo.Controller;

import com.response.demo.Dto.Responsedto;
import com.response.demo.Enitiy.Product;
import com.response.demo.Service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.lang.ref.PhantomReference;
import java.util.List;

@RestController
@RequestMapping("product")
public class ProductController {
    private  ProductService productService;

    public  ProductController(ProductService productService){
        this.productService = productService;
    }

@PostMapping("add")
    public Product createProduct(@RequestBody Product product){
        Product product1 = productService.add(product);
        return  product1;

}
@GetMapping("all")
    public List<Product> getall(){
        return productService.getall();

}
@GetMapping("{id}")
    public Product get(@PathVariable Long id    ){
        return productService.get(id);
}
@GetMapping("des/{id}")
    public Responsedto getone(@PathVariable Long id){
        return  productService.getone(id);

}
@DeleteMapping("delete")
    public Product delete(@RequestParam Long id){
        return  productService.del(id);
}
    @PutMapping("/{id}")
    public Product updateFull(@PathVariable Long id, @RequestBody Product newProduct) {
        return productService.up(id, newProduct);
    }


}
