package com.setecsu54.su54projectposapi.repositories;

import com.setecsu54.su54projectposapi.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepositories extends JpaRepository<Product, Integer> {

    Product findProductById(int id);

    @Query(nativeQuery = true,value ="select  * from product where name=;name")
    Product findProductByName(String name);

    Product findProductByBarcode(long barcode);

    boolean existsByNameAndIdNot(String name, int id);

    boolean existsByBarcodeAndIdNot(long barcode, int id);

    boolean existsByName(String name);

    boolean existsByBarcode(long barcode);
}
