class Cashier {

    int n;
    int discount;
    int count = 0;
    Map<Integer,Integer> map = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
        
    }
    
    public double getBill(int[] product, int[] amount) {
        double sum = 0;
        count++;
        for(int i=0;i<product.length;i++){
            int ele = product[i];
            double s = (double)amount[i] * (double)map.get(ele);
            sum = sum + s;
        }
        if(count%n==0){
            sum = sum * ((double)100 - (double)discount)/(double)100;
        }
        return sum;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */