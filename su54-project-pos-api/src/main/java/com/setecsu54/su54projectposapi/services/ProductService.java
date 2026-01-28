package com.setecsu54.su54projectposapi.services;

import com.setecsu54.su54projectposapi.configurations.FileUploadUtil;
import com.setecsu54.su54projectposapi.exceptions.MyResourceNotFoundException;
import com.setecsu54.su54projectposapi.models.Category;
import com.setecsu54.su54projectposapi.models.Product;
import com.setecsu54.su54projectposapi.repositories.ProductRepositories;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {
    @Value("${file.upload-dir}")
    private String uploads;
    @Autowired
    private final ProductRepositories productRepositories;
    public ProductService(final ProductRepositories productRepositories) {
        this.productRepositories = productRepositories;
    }

    public String getUrlServer(){
        return ServletUriComponentsBuilder.fromCurrentContextPath().build().toUriString();
    }
    public List<Product> getAllProduct() {
        var products = productRepositories.findAll();
        List<Product> productList = new ArrayList<>();
        for(Product product : products) {
            Product product1=new Product();
            product1.setId(product.getId());
            product1.setName(product.getName());
            product1.setBarcode(product.getBarcode());
            product1.setPhoto(this.getUrlServer()+this.uploads+product.getPhoto());
            productList.add(product1);
        }
        return productList;
    }

    public Product findProductById(int id) {
        var product = productRepositories.findProductById(id);
        if (product == null) {
            throw new MyResourceNotFoundException("Product not found with this id:"+ id);
        }
        return product;
    }

    public void createProduct(String name, long barcode, double sellPrice, int unitInstock, int categoryId, MultipartFile file) throws IOException {
        Product product = new Product();
        product.setName(name);
        product.setBarcode(barcode);
        product.setSellPrice(sellPrice);
        product.setUnitInStock(unitInstock);

        Category category = new Category();
        category.setId(categoryId);
        product.setCategory(category);
        if(this.productRepositories.existsByName(name)){
            throw  new MyResourceNotFoundException("Product with name" +
                    name + " already exists");
        }
        if(this.productRepositories.existsByBarcode(barcode)){

            throw  new MyResourceNotFoundException("Product with barcode" +
                    barcode + " already exists");
        }
        if (file != null && !file.isEmpty()) {
            String fileName = UUID.randomUUID()+"-"+ file.getOriginalFilename();
            FileUploadUtil.saveFile(uploads, fileName,file);
            product.setPhoto(fileName);
        }else {
            product.setPhoto("");
        }

        this.productRepositories.save(product);
    }
    public void findProductByName(String name) {
        var product=this.productRepositories.findProductByName(name);
        if (product != null) {
            throw new MyResourceNotFoundException("Product name has been " +
                    "already:"+ name);
        }
    }
    public void findProductByBarcode(long barcode) {
        var product=this.productRepositories.findProductByBarcode(barcode);
        if (product != null) {
            throw new MyResourceNotFoundException("Product barcode has been " +
                    "already:"+ barcode);
        }
    }
    @Transactional
    public Product updateProductById(int id, String name, long barcode, double sellPrice, int unitInstock, int categoryId, MultipartFile file) throws IOException {
        var productExisting = findProductById(id);

        if (productRepositories.existsByNameAndIdNot(name,id)){
            throw new MyResourceNotFoundException("Product "
                    + name + " already exists");
        }
        if (productRepositories.existsByBarcodeAndIdNot(barcode,id)){
            throw new MyResourceNotFoundException("Product "
                    + barcode + " already exists");
        }

        productExisting.setName(name);
        productExisting.setBarcode(barcode);
        productExisting.setSellPrice(sellPrice);
        productExisting.setUnitInStock(unitInstock);

        Category category = productExisting.getCategory();
        productExisting.setCategory(category);
        this.findProductByName(name);
        this.findProductByBarcode(barcode);

        if (productExisting.getPhoto() != null && !productExisting.getPhoto().isEmpty()) {
            if (file != null && !file.isEmpty()) {
                FileUploadUtil.removePhoto(this.uploads, productExisting
                        .getPhoto());
                String fileName = UUID.randomUUID() + "-" +
                        file.getOriginalFilename();
                FileUploadUtil.saveFile(uploads, fileName, file);
                productExisting.setPhoto(fileName);
            }
        } else {
            if (file != null && !file.isEmpty()) {
                String fileName = UUID.randomUUID() + "-" +
                        file.getOriginalFilename();
                FileUploadUtil.saveFile(uploads, fileName, file);
                productExisting.setPhoto(fileName);
            }
        }
        return this.productRepositories.save(productExisting);
    }

    public void deleteProductById(int id) throws IOException {
        var existingProduct=this.findProductById(id);
        if(existingProduct == null && !existingProduct.getPhoto().isEmpty()){
                FileUploadUtil.removePhoto(this.uploads, existingProduct.getPhoto());
        }
        this.productRepositories.delete(existingProduct);
    }
}
