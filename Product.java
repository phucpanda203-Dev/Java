package Java;

public class Product {
    private String name;
    private String id;
    private Double price;

    public Product(String name, String id, Double price){
        this.name = name;
        this.id = id;
        this.price = price;
    }
    public String getName(){
        return name;
    }

    public String getid(){
        return id;
    }

    public Double getPrice(){
        return price;
    }

    public void setName(String name){
        this.name = name;
    }
    
    public void setId(String id){
        this.id = id;
    }
    
    public void setPrice(Double price){
        this.price = price;
    }

    public Double getTax(){
        return price * 0.1;
    }
}
