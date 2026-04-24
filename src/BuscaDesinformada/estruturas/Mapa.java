package BuscaDesinformada.estruturas;

import java.util.List;

public class Mapa {
    private List<Estado> estados;

    public List<Estado> getEstados() {
        return estados;
    }

    public void setEstados(List<Estado> estados) {
        this.estados = estados;
    }

    public Estado getEstado(String e){
        for(int i = 0; i<estados.size()-1; i++){
            if(estados.get(i).getNome() == e){
                return estados.get(i);
            }
        }
        return null;
    }

    public void print(){
        for(int i = 0; i < estados.size() - 1; i++){
            estados.get(i).print();
        }
    }
}
