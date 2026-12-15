package com.response.demo.Service;

import com.response.demo.Dto.Responsedto;
import com.response.demo.Enitiy.Product;
import com.response.demo.Repo.ProductRepo;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {
    private ProductRepo productRepo;

    public ProductService(ProductRepo productRepo){
        this.productRepo = productRepo;
    }

public Product add(Product product){
        Product product1 = productRepo.save(product);
        return  product1;
}

public List<Product> getall(){
        return  productRepo.findAll();

}
    public Product get(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found with id: " + id));
    }

    public Responsedto getone(Long id) {
        Product a = productRepo.findById(id)
                .orElseThrow(()->new RuntimeException("no found"));
        Responsedto b  = new Responsedto();
        b.setDes(a.getDes());
        b.setName(a.getName());
        b.setPrice(a.getPrice());
        return b;
    }
    public Product del(Long id){
     Product b = productRepo.findById(id).orElseThrow(()->new RuntimeException("dods not exist"));
     productRepo.delete(b);
     return b;

    }
    public Product up(Long id, Product newproduct){
        Product ashu = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("not found"));

        ashu.setDes(newproduct.getDes());
        ashu.setName(newproduct.getName());
        ashu.setPrice(newproduct.getPrice());


        return productRepo.save(ashu);

    }

}