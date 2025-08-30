package in.ashokIt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokIt.user.Product;

public interface ProductRepo extends JpaRepository<Product, Integer> {

}
