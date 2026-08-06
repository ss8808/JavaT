package week2.Exercise.Exer2.Exe3;

public class Order {
    int id;
    String custName;
    Double price;
    Boolean isCompleted;

    public Order(int id, String custName, Double price, Boolean isCompleted) {
        this.id = id;
        this.custName = custName;
        this.price = price;
        this.isCompleted = isCompleted;
    }

    public int getId() {
        return id;
    }

    public String getCustName() {
        return custName;
    }

    public Double getPrice() {
        return price;
    }

    public Boolean getCompleted() {
        return isCompleted;
    }

    public Boolean getIsComplete() {
        if (isCompleted) {
            return true;
        }
        return false;
    }
}
