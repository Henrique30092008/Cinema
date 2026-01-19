public class IngressosVip extends Ingresso {

    public IngressosVip(String NomeFilme, double Preco){

        super(NomeFilme, Preco * 1.50);
    }

    @Override
    public void imprimirTipo(){

        System.out.println("Ingresso Filme para: " + getNomeFilme());
        System.out.println("Beneficios: Camarote ! ");

    }


}