public class Produto {
    private int id;
    private String name;
    private float price;
    private String categoria;

    public Produto(int id,String name, float price, String categoria){
        this.id=id;
        this.name = name;
        this.price = price;
        this.categoria=categoria;
    }

    public String getName(){
        return this.name;
    }
    public float getPrice(){
        return this.price;
    }
    public float getId(){
        return this.id;
    }
    public String getCategoria(){
        return this.categoria;
    }

}
