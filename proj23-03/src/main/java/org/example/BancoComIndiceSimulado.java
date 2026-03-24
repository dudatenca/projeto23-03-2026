package org.example;

import java.util.HashMap;
import java.util.Map;

public class BancoComIndiceSimulado {
    private Map<Integer, Cliente> tabela;

    private NoIndice raiz;

    public BancoComIndiceSimulado(){
        tabela = new HashMap<>();
        carregarTabela();
        montarIndice();
    }

    private void carregarTabela(){
        tabela.put(101, new Cliente(101, "Ana", "Araraquara"));
        tabela.put(200, new Cliente(200, "Maria", "Mogi das Cruzes"));
        tabela.put(310, new Cliente(310, "Nanda", "Ribeirão Preto"));
        tabela.put(402, new Cliente(402, "Fernanda", "Ribeirão Preto"));
        tabela.put(609, new Cliente(609, "Luíza", "Maranhão"));
        tabela.put(622, new Cliente(622, "Carla", "Pirenópolis"));
    }

    private void montarIndice(){
        raiz = new NoIndice(false);
        raiz.chaves.add(310);
        raiz.chaves.add(402);

        NoIndice folha1 = new NoIndice(true);
        folha1.chaves.add(609);
        folha1.chaves.add(622);

        NoIndice folha2 = new NoIndice(true);
        folha2.chaves.add(101);
        folha2.chaves.add(310);

        NoIndice folha3 = new NoIndice(true);
        folha3.chaves.add(200);
        folha3.chaves.add(310);

        raiz.filhos.add(folha1);
        raiz.filhos.add(folha2);
        raiz.filhos.add(folha3);
    }

    public Cliente buscaClientePorId(int idBuscado){
        System.out.println("Iniciando a busca pelo cliente id: " + idBuscado + "...");
        boolean encontrado = buscarNoIndice(raiz,idBuscado);

        if (encontrado) {
            System.out.println(("ID encontrado no indice. Buscando registro na tabela..."));
            return tabela.get(idBuscado);
        }else{
            System.out.println(("ID não encontrado no indice."));
            return null;
        }
    }

    private boolean buscarNoIndice(NoIndice no, int valor){
        System.out.println("Visitando nó indice: " + no.chaves);

        int i = 0;

        while(i < no.chaves.size() && valor > no.chaves.get(i)){
            i++;
        }
        if(no.folha){
            if(no.chaves.contains(valor)){
                System.out.println("ID: " + valor + " encontrado na folha " + no.chaves);
                return true;
            }else{
                System.out.println("Cheguei na folha " + no.chaves + " e não encontrei o ID");
                return false;
            }
        }
        System.out.println("Descendo para o filho " + i + "...");
        return buscarNoIndice(no.filhos.get(i), valor);
    }
}
