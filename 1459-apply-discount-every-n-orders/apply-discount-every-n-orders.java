class Cashier {
    Map<Integer,Integer> mp=new HashMap<>();
    public int discount=0;
    public int n=0;
    public int count=0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.discount=discount;
        this.n=n;
        for(int i=0;i<products.length;i++){
            mp.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill=0.0;
        for(int i=0;i<product.length;i++){
            int val=mp.get(product[i]);
            bill+=(double)(val*amount[i]);
        }
        if(count%n==0){
            return bill*((100-discount)/100.0);
        }
        return bill;

    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */