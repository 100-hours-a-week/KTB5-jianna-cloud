public class Tea extends Beverage{
    private String milk;
    private String taste;

    public Tea(int orderNum, String name, int price, String temperature,
               String milk, String taste) {
        super(orderNum, name, price, temperature);
        // NONE/NORMAL/OAT
        this.milk = milk;
        // GREEN/BLACK/HERB
        this.taste = taste;
    }

    @Override
    public int calculatePrice(){
        int total = super.calculatePrice();
        if ("NORMAL".equals(milk)) {
            total += 1000;
        } else if ("OAT".equals(milk)) {
            total += 1500;
        }
        return total;
    }
}