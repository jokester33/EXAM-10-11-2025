package q1;

//Mainclass  to display  the final product sales report
public class ProductSalesReport {

    public static void main(String[] args) {

        //Product sales data for two years

        int[][] salesData = {
                {300, 150, 700}, // Year 1
                {250, 200, 600} // Year 2
        };


        ProductSales ps = new ProductSales();

        int total = ps.TotalSales(salesData);
        double average = ps.AverageSales(salesData);
        int max = ps.MaxSale(salesData);
        int min = ps.MinSale(salesData);

        //Display the total,average,max and min sales

        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("---------------------------");
        System.out.println("Total sales: " + total);
        System.out.println("Average sales: " + Math.round(average));
        System.out.println("Maximum sale: " + max);
        System.out.println("Minimum sale: " + min);
    }
}
