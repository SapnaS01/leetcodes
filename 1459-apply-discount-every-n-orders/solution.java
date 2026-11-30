class Cashier {

    private final int n;
    private final double discountFactor;
    private final Map<Integer, Integer> priceById;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountFactor = (100 - discount) / 100.0;
        this.priceById = new HashMap<>(products.length * 2);
        for (int i = 0; i < products.length; i++) {
            priceById.put(products[i], prices[i]);
        }
        this.customerCount = 0;
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        long subtotal = 0;
        for (int i = 0; i < product.length; i++) {
            subtotal += (long) priceById.get(product[i]) * amount[i];
        }

        if (customerCount % n == 0) {
            return subtotal * discountFactor;
        }
        return subtotal;
    }
}



/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
