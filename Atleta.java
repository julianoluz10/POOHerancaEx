public class Atleta extends Pessoa {
    //1.Atributo
    public String esporte;

     //Metodo construtor
    public Atleta(String nome ,String esporte){
        super(nome);
        this.esporte=esporte;
    }
    public String getEsporte(){
        return esporte;
    }

}
