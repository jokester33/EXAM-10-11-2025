package q1;

import static org.junit.Assert.*;
import org.junit.Test;

public class ProductSalesTest {

    int[][] salesData = {
            {300, 150, 700},
            {250, 200, 600}
    };

    ProductSales ps = new ProductSales();

    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        int result = ps.TotalSales(salesData);
        assertEquals(2200, result);
    }

    @Test
    public void AverageSales_ReturnsAverageProductSales() {
        double result = ps.AverageSales(salesData);
        assertEquals(366.67, result, 0.01); // delta allows rounding tolerance
    }

    @Test
    public void MaxSale_ReturnsMaximumSale() {
        int result = ps.MaxSale(salesData);
        assertEquals(700, result);
    }

    @Test
    public void MinSale_ReturnsMinimumSale() {
        int result = ps.MinSale(salesData);
        assertEquals(150, result);
    }
}

