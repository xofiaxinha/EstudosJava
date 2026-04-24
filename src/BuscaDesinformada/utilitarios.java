package BuscaDesinformada;

import BuscaDesinformada.estruturas.Estado;
import BuscaDesinformada.estruturas.Mapa;
import BuscaDesinformada.estruturas.Transicao;

import java.util.Arrays;
import java.util.List;

public class utilitarios {
    public static Mapa construirMapa(){
        Mapa mapa = new Mapa();
        Estado fortaleza = new Estado("Fortaleza");
        Estado caucaia = new Estado("Caucaia");
        Estado maracanau = new Estado("Maracanaú");
        Estado aracati = new Estado("Aracati");
        Estado chorozinho = new Estado("Chorozinho");
        Estado baturite = new Estado("Baturité");
        Estado caninde = new Estado("Canindé");
        Estado itapipoca = new Estado("Itapipoca");
        Estado limoeiro = new Estado("Limoeiro do Norte");
        Estado santaQuiteria = new Estado("Santa Quitéria");
        Estado sobral = new Estado("Sobral");
        Estado moradaNova = new Estado("Morada Nova");
        Estado quixada = new Estado("Quixadá");
        Estado quixeramobim = new Estado("Quixeramobim");
        Estado tiangua = new Estado("Tianguá");
        Estado crateus = new Estado("Crateús");
        Estado senadorPompeu = new Estado("Senador Pompeu");
        Estado taua = new Estado("Tauá");
        Estado iguatu = new Estado("Iguatu");
        Estado juazeiro = new Estado("Juazeiro do Norte");
        Estado crato = new Estado("Crato");

        fortaleza.setTransicoes(Arrays.asList(
                new Transicao(caucaia, 15),
                new Transicao(maracanau, 25),
                new Transicao(caninde, 120),
                new Transicao(aracati, 150),
                new Transicao(chorozinho, 70)));

        caucaia.setTransicoes(Arrays.asList(
                new Transicao(fortaleza, 15),
                new Transicao(itapipoca, 110)));

        maracanau.setTransicoes(Arrays.asList(
                new Transicao(fortaleza, 25),
                new Transicao(baturite, 80)));

        aracati.setTransicoes(Arrays.asList(
                new Transicao(fortaleza, 150),
                new Transicao(limoeiro, 112)));

        chorozinho.setTransicoes(Arrays.asList(
                new Transicao(fortaleza, 70),
                new Transicao(quixada, 90)
        ));

        baturite.setTransicoes(Arrays.asList(
                new Transicao(maracanau, 80),
                new Transicao(quixada, 70)
        ));

        caninde.setTransicoes(Arrays.asList(
                new Transicao(fortaleza, 120),
                new Transicao(quixada, 115),
                new Transicao(santaQuiteria, 100)
        ));

        itapipoca.setTransicoes(Arrays.asList(
                new Transicao(caucaia, 110),
                new Transicao(sobral, 110)
        ));

        limoeiro.setTransicoes(Arrays.asList(
                new Transicao(aracati, 112),
                new Transicao(moradaNova, 38)
        ));

        santaQuiteria.setTransicoes(Arrays.asList(
                new Transicao(caninde, 100),
                new Transicao(sobral, 75),
                new Transicao(crateus, 140)
        ));

        sobral.setTransicoes(Arrays.asList(
                new Transicao(itapipoca, 110),
                new Transicao(santaQuiteria, 75),
                new Transicao(tiangua, 90)
        ));

        moradaNova.setTransicoes(Arrays.asList(
                new Transicao(limoeiro, 38),
                new Transicao(quixada, 85)
        ));

        quixada.setTransicoes(Arrays.asList(
                new Transicao(baturite, 70),
                new Transicao(caninde, 115),
                new Transicao(moradaNova, 85),
                new Transicao(quixeramobim, 45),
                new Transicao(chorozinho, 90)
        ));

        quixeramobim.setTransicoes(Arrays.asList(
                new Transicao(quixada, 45),
                new Transicao(senadorPompeu, 65)
        ));

        tiangua.setTransicoes(Arrays.asList(
                new Transicao(sobral, 90)
        ));

        crateus.setTransicoes(Arrays.asList(
                new Transicao(santaQuiteria, 140),
                new Transicao(taua, 130)
        ));

        senadorPompeu.setTransicoes(Arrays.asList(
                new Transicao(quixeramobim, 65),
                new Transicao(taua, 150),
                new Transicao(iguatu, 100)
        ));

        taua.setTransicoes(Arrays.asList(
                new Transicao(crateus, 130),
                new Transicao(senadorPompeu, 150)
        ));

        iguatu.setTransicoes(Arrays.asList(
                new Transicao(senadorPompeu, 100),
                new Transicao(juazeiro, 155)
        ));

        juazeiro.setTransicoes(Arrays.asList(
                new Transicao(iguatu, 155),
                new Transicao(crato, 15)
        ));

        crato.setTransicoes(Arrays.asList(
                new Transicao(juazeiro, 15)
        ));


        mapa.setEstados(Arrays.asList(fortaleza, caucaia, maracanau, aracati, chorozinho, baturite, caninde,
                itapipoca, limoeiro, santaQuiteria, sobral, moradaNova, quixada, quixeramobim,
                tiangua, crateus, senadorPompeu, taua, iguatu, juazeiro, crato));
        return mapa;
    }
}
