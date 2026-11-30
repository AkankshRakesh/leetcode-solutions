class Cashier {
    int currN = 0;
    int n;
    double discount;
    HashMap<Integer, Integer> price = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = (double)discount;
        for(int i = 0; i < products.length; i++) price.put(products[i], prices[i]);
    }
    
    public double getBill(int[] product, int[] amount) {
        double total = 0;
        currN++;
        for(int i = 0; i < product.length; i++){
            int currPrice = price.get(product[i]);
            total += (currPrice * amount[i]);
        }

        if(currN == n){
            total = total * ((100 - discount) / 100);
            currN = 0;
        }

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */