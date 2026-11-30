class Cashier {
    int currN = 0;
    int n;
    double discount;
    unordered_map<int, int> price;

public:
    Cashier(int n, int discount, vector<int>& products, vector<int>& prices) {
        this->n = n;
        this->discount = (double)discount;

        for (int i = 0; i < products.size(); i++)
            price[products[i]] = prices[i];
    }

    double getBill(vector<int> product, vector<int> amount) {
        double total = 0;
        currN++;

        for (int i = 0; i < product.size(); i++) {
            int currPrice = price[product[i]];
            total += (currPrice * amount[i]);
        }

        if (currN == n) {
            total = total * ((100 - discount) / 100);
            currN = 0;
        }

        return total;
    }
};