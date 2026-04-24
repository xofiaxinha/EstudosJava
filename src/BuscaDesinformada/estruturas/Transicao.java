package BuscaDesinformada.estruturas;

public class Transicao {
    private Estado destino;
    private int custo;

    public Transicao(Estado destino, int custo){
        setDestino(destino);
        setCusto(custo);
    }
    public Estado getDestino() {
        return destino;
    }

    public int getCusto() {
        return custo;
    }

    public void setCusto(int custo) {
        this.custo = custo;
    }

    public void setDestino(Estado destino) {
        this.destino = destino;
    }

    public void print(){
        System.out.println("Vai para " + destino.getNome() + " com custo " + custo);
    }
}
