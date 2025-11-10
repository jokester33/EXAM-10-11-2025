package q2;

import static org.junit.Assert.*;
        import org.junit.Test;

public class ProductSalesTest {

    ProductSales ps = new ProductSales();

    @Test
    public void GetSalesOverLimit_ReturnsNumberOfSales() {
        int result = ps.GetSalesOverLimit();
        assertEquals(2, result);
    }

    @Test
    public void GetSalesUnderLimit_ReturnsNumberOfSales() {
        int result = ps.GetSalesUnderLimit();
        assertEquals(4, result);
    }
}