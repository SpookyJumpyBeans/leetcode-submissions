// 1357. Apply Discount Every n Orders
// https://leetcode.com/problems/apply-discount-every-n-orders/
// Medium | Java | Accepted 2026-11-30
// Runtime 125 ms | Memory 85.4 MB

class Cashier {
    Map<Integer, Integer> idToPrice = new HashMap<>();
    int n;
    double discount = 0;
    int curr = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = (double) (100-discount)/100;
        for(int i = 0; i<products.length; i++)
        {
            idToPrice.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        curr++;
        for(int i = 0; i<product.length; i++)
        {
            bill += idToPrice.get(product[i])*amount[i];
        }
        if(curr%n==0)
        {
            bill*=discount;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
