package ap2._2.freddy.quispe.service.impl;

import ap2._2.freddy.quispe.model.Product;
import ap2._2.freddy.quispe.repository.ProductRepository;
import ap2._2.freddy.quispe.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Flux<Product> findAll() {
        log.info("Mostrando todos los productos");
        return productRepository.findAll();
    }

    @Override
    public Mono<Product> findById(Long id) {
        log.info("Mostrando producto por ID: " + id);
        return productRepository.findById(id);
    }

    @Override
    public Mono<Product> save(Product product) {
        log.info("Registrando producto: " + product.toString());
        product.setStatus(true);
        return productRepository.save(product);
    }

    @Override
    public Mono<Product> update(Product product) {
        log.info("Actualizando producto: " + product.toString());
        product.setStatus(true);
        return productRepository.save(product);
    }
    
    @Override
    public Mono<Void> delete(Long id) {
        log.info("Eliminando producto con ID: " + id);
        return productRepository.deleteById(id);
    }

}