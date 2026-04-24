package BuscaDesinformada;

import BuscaDesinformada.estruturas.Estado;
import BuscaDesinformada.estruturas.Mapa;
import BuscaDesinformada.estruturas.Node;
import BuscaDesinformada.estruturas.Transicao;

import java.util.*;

public class Main {
    public static boolean in(Node n, LinkedList<Node> lista){
        for(int i = 0; i<lista.size() - 1; i++){
            if(lista.get(i) == n) return true;
        }
        return false;
    }
    public static Node BFS(Node raiz, Estado objetivo){
        LinkedList<Node> borda = new LinkedList<Node>();
        borda.add(raiz);
        LinkedList<Node> visitados = new LinkedList<Node>();
        while (!borda.isEmpty()){
            Node v = borda.poll();
            visitados.add(v);
            List<Transicao> transicaos = v.getEstado().getTransicoes();
            for(int i = 0; i < transicaos.size()-1; i++){
                Node filho = new Node(transicaos.get(i).getDestino(), v, v.getCusto() + transicaos.get(i).getCusto());
                if(!in(filho, visitados) && !in(filho, borda)){
                    if(filho.getEstado() == objetivo) return filho;
                    borda.add(filho);
                }
            }
        }
        return null;
    }
    public static void main(String[] args){
        Mapa mapa = utilitarios.construirMapa();
        Estado inicio = mapa.getEstado("Fortaleza");
        Estado destino = mapa.getEstado("Quixadá");

        Node noBFS = BFS(new Node(inicio, null, 0), destino);
        System.out.println("Busca BFS:");
        while (noBFS != null){
            System.out.println(noBFS.getEstado().getNome());
            noBFS = noBFS.getPai();
        }
    }
}
