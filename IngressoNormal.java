public class IngressoNormal extends Ingresso {

    public IngressoNormal(String NomeFilme, double Preco) {
        super(NomeFilme, Preco);
    }

    @Override
    public void imprimirTipo(){
        System.out.println("Ingresso comum para " + getNomeFilme());
        System.out.println("Tipo: Assento padrao");

    }

}