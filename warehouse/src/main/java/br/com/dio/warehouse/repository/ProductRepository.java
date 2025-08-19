package br.com.dio.warehouse.repository;

import br.com.dio.warehouse.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

