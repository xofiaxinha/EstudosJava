package BuscaDesinformada.estruturas;

public class Node {
    private Estado estado;
    private Node pai;
    private int custo;

    public Node(Estado e, Node pai, int custo){
        this.estado = e;
        this.pai = pai;
        this.custo = custo;
    }

    public void setCusto(int custo) {
        this.custo = custo;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public void setPai(Node pai) {
        this.pai = pai;
    }

    public Node getPai() {
        return pai;
    }

    public int getCusto() {
        return custo;
    }

    public Estado getEstado() {
        return estado;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Node){
            return ((Node) obj).estado == this.getEstado();
        }
        return false;
    }
}
