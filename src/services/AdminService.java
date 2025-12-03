package services;

import model.Product;

public class AdminService {
    private final ProductCatalogService catalogService;

    public AdminService(ProductCatalogService catalogService) {
        this.catalogService = catalogService;
    }

    public void addProduct(Product product) {
        catalogService.addProduct(product);
    }
}
