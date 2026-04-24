package BuscaDesinformada.estruturas;

import java.util.List;

public class Estado {
    private String nome;
    private List<Transicao> transicoes;

    public Estado(String nome){
        setNome(nome);
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

    public List<Transicao> getTransicoes() {
        return transicoes;
    }

    public void setTransicoes(List<Transicao> transicoes) {
        this.transicoes = transicoes;
    }

    public void print(){
        System.out.println("Estado atual: " + nome);
        for(int i = 0; i<transicoes.size()-1; i++){
            transicoes.get(i).print();
        }
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Estado) {
            return ((Estado) obj).nome == this.nome;
        }
        return false;
    }
}
