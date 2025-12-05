public class ProdutoDigital extends Produto {
    String link;
    public ProdutoDigital(int id,String name, float price, String categoria, String link){
        super(id,name,price,categoria);
        this.link = link;
    }
}
