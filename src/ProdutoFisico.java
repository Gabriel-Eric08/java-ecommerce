public class ProdutoFisico extends Produto {
    float peso;
    float frete;

    public ProdutoFisico(int id,String name, float price, String categoria, float peso, float frete){
        super(id,name,price,categoria);
        this.peso=peso;
        this.frete=frete;
    }
}
