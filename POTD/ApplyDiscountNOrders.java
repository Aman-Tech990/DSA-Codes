class Cashier {
    int count = 0;
    int n;
    int discount;
    private int[] pricesMap = new int[201];

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i=0; i<products.length; i++) {
            pricesMap[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;
        for(int i=0; i<product.length; i++) {
            bill += (double)(pricesMap[product[i]] * amount[i]);
        }

        if ((count % n) == 0) {
            bill = bill * ((100 - discount) / 100.0);
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */