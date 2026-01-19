public abstract class Ingresso {

        private String NomeFilme;
        private double Preco;

        public Ingresso(String NomeFilme, double Preco) {

        this.NomeFilme = NomeFilme;
        this.Preco = Preco;

        }

        public String getNomeFilme() {
            return this.NomeFilme;
        }

        public double getPreco() {
            return this.Preco;
        }

        public abstract void imprimirTipo();
    
}
