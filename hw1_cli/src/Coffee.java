public class Coffee extends Beverage {
    private int shots;
    private boolean isDecaf;
    // NONE/NORMAL/OAT
    private String milk;
    // ORIGINAL/VANILLA/HAZELNUT
    private String taste;

    public Coffee(int orderNum, String name, int price, String temperature,
                  int shots, boolean isDecaf, String milk, String taste) {
        super(orderNum, name, price, temperature);
        this.shots = shots;
        this.isDecaf = isDecaf;
        this.milk = milk;
        this.taste = taste;
    }

    @Override
    public int calculatePrice(){
        int total = super.calculatePrice();
        total += shots * 300;

        if(isDecaf){
            total += 500;
        }
        if ("NORMAL".equals(milk)) {
            total += 500;
        } else if ("OAT".equals(milk)) {
            total += 1000;
        }
        if ("VANILLA".equals(taste) || "HAZELNUT".equals(taste)) {
            total += 500;
        }
        return total;
    }
}