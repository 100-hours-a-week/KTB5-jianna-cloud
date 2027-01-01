public class Beverage {
    private int orderNum;
    private String name;
    private int price;
    private String temperature;

    public Beverage(int orderNum, String name, int price, String temperature){
        this.orderNum = orderNum;
        this.name = name;
        this.price = price;
        this.temperature = temperature;
    }

    public int calculatePrice(){
        return price;
    }

    public void orderLog() {
        System.out.println("#" + orderNum + " [" + temperature + "] " + name + " - " + calculatePrice() + "원");
    }
}