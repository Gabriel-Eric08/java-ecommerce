public class Cliente {
    private int id;
    private String name;
    private String email;
    private String endereco;

    public Cliente(int id, String name, String email, String endereco){
        this.id = id;
        this.name =name;
        this.email = email;
        this.endereco = endereco;
    }
    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public String getEmail(){
        return this.email;
    }
    public String getEndereco(){
        return this.endereco;
    }
}
