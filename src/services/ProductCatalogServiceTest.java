package services;

import model.Product;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductCatalogServiceTest {

    @Test
    public void testAddProductsToCatalog() {
        // Arrange
        ProductCatalogService catalogService = new ProductCatalogService();
        AdminService adminService = new AdminService(catalogService);

        Product p1 = new Product(101, "Blue Jeans", 49.99, 10, "Pants", "M", "Blue");
        Product p2 = new Product(102, "White T-Shirt", 19.99, 15, "Tops", "L", "White");
        Product p3 = new Product(103, "Black Jacket", 89.99, 5, "Outerwear", "M", "Black");
        Product p4 = new Product(104, "Red Dress", 59.99, 8, "Dresses", "S", "Red");
        Product p5 = new Product(105, "Gray Sweater", 39.99, 12, "Tops", "L", "Gray");

        // Act
        adminService.addProduct(p1);
        adminService.addProduct(p2);
        adminService.addProduct(p3);
        adminService.addProduct(p4);
        adminService.addProduct(p5);

        // Assert
        assertEquals(5, catalogService.getAllProducts().size());
    }

    @Test
    public void testFilterByCategoryTops() {
        // Arrange
        ProductCatalogService catalogService = new ProductCatalogService();
        AdminService adminService = new AdminService(catalogService);

        Product p1 = new Product(101, "Blue Jeans", 49.99, 10, "Pants", "M", "Blue");
        Product p2 = new Product(102, "White T-Shirt", 19.99, 15, "Tops", "L", "White");
        Product p3 = new Product(103, "Black Jacket", 89.99, 5, "Outerwear", "M", "Black");
        Product p4 = new Product(104, "Red Dress", 59.99, 8, "Dresses", "S", "Red");
        Product p5 = new Product(105, "Gray Sweater", 39.99, 12, "Tops", "L", "Gray");

        adminService.addProduct(p1);
        adminService.addProduct(p2);
        adminService.addProduct(p3);
        adminService.addProduct(p4);
        adminService.addProduct(p5);

        // Act
        List<Product> tops = catalogService.filterByCategory("Tops");

        // Assert
        assertEquals(2, tops.size());  // White T-Shirt, Gray Sweater
    }

    @Test
    public void testFilterByPriceRange20to50() {
        // TC03: Filter by price range 20–50
        ProductCatalogService catalogService = new ProductCatalogService();
        AdminService adminService = new AdminService(catalogService);

        Product p1 = new Product(101, "Blue Jeans", 49.99, 10, "Pants", "M", "Blue");
        Product p2 = new Product(102, "White T-Shirt", 19.99, 15, "Tops", "L", "White");
        Product p3 = new Product(103, "Black Jacket", 89.99, 5, "Outerwear", "M", "Black");
        Product p4 = new Product(104, "Red Dress", 59.99, 8, "Dresses", "S", "Red");
        Product p5 = new Product(105, "Gray Sweater", 39.99, 12, "Tops", "L", "Gray");

        adminService.addProduct(p1);
        adminService.addProduct(p2);
        adminService.addProduct(p3);
        adminService.addProduct(p4);
        adminService.addProduct(p5);

        // Act
        List<Product> midRange = catalogService.filterByPriceRange(20.0, 50.0);

        // Assert → Only Blue Jeans (49.99) and Gray Sweater (39.99)
        assertEquals(2, midRange.size());
    }
}


