package com.example.demo;

import com.example.demo.model.Artista;
import com.example.demo.model.Musica;
import com.example.demo.model.Tipo;
import com.example.demo.repository.ArtistaRepository;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {

    private List<Artista> artistas = new ArrayList<>();
    private List<Musica> musicas = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    private ArtistaRepository repository;

    String logo = "\n┓          ┓     \n┃   ┏┓  ┓  ┃┏  ┏┓\n┗┛  ┗┻  ┗  ┛┗  ┗┛\n                 \n´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´\n";

    private Optional<Artista> nomeF;

    private String nome;

    public Principal(ArtistaRepository repository){

        this.repository = repository;
    }

    public void Menu(){
        while(true){

            System.out.println("\n"+Cores.VERMELHO_BRIGHT + "┓          ┓     \n" +
                                                       "┃   ┏┓  ┓  ┃┏  ┏┓\n" +
                                                       "┗┛  ┗┻  ┗  ┛┗  ┗┛\n" +
                                                       "                 \n"+ Cores.VERMELHO+"´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´´");
            System.out.println(Cores.VERMELHO_BRIGHT + "1" + Cores.BRANCO + Cores.NEGRITO + " | "+ Cores.RESET + "Cadastrar Artistas\n"+
                               Cores.VERMELHO_BRIGHT + "2" + Cores.BRANCO + Cores.NEGRITO + " | "+ Cores.RESET + "Cadastrar Músicas\n"+
                               Cores.VERMELHO_BRIGHT + "3" + Cores.BRANCO + Cores.NEGRITO + " | "+ Cores.RESET + "Listar Músicas\n"+
                               Cores.VERMELHO_BRIGHT + "4" + Cores.BRANCO + Cores.NEGRITO + " | "+ Cores.RESET + "Buscar Músicas por Artistas\n"+
                               Cores.VERMELHO_BRIGHT + "5" + Cores.BRANCO + Cores.NEGRITO + " | "+ Cores.RESET + "Pesquisar dados sobre um Artista\n"+
                               Cores.VERMELHO_BRIGHT + "0" + Cores.BRANCO + Cores.NEGRITO + " | "+ Cores.RESET + "Sair\n");

            int resposta = scanner.nextInt();
            scanner.nextLine();
            if (resposta == 1){
                CadastArtistas();
            }else if(resposta == 2) {
                CadastMusicas();
            }else if(resposta == 3){
                ListMusicas();
            }else if(resposta == 4){
                BuscMusicas();
            }else if(resposta == 5) {
                DadosArtista();
            }else if(resposta == 0){
                System.out.printf("Bye bye!");
                break;
            }else {
                System.out.println("Char not found");
                break;}

        }
        }//menu

    public void CadastArtistas(){
        System.out.println("Nome:");

        nome = scanner.nextLine();
        nomeF = repository.findByNomeIgnoreCase(nome);

        if(nomeF.isPresent()){
            System.out.println(Color.CYAN + "N-ISP");

            System.out.println(Cores.VERMELHO_BRIGHT + "Artista já cadastrado! "+nomeF.get()+ Cores.RESET);

        }else {
            System.out.println(Color.CYAN + "DS-N");

            System.out.println("Tipo:\n1. Solo\n2. Banda");
            int tipoN = scanner.nextInt();
            scanner.nextLine();

            if (tipoN == 1) {
                artistas.add(new Artista(nome, Tipo.SOLO));
                repository.save(new Artista(nome, Tipo.SOLO));
            } else if (tipoN == 2) {
                artistas.add(new Artista(nome, Tipo.BANDA));
                repository.save(new Artista(nome, Tipo.BANDA));
            } else {
                System.out.println(Cores.VERMELHO_BRIGHT + "Opção não encontrada!"+ Cores.RESET );
            }

            System.out.printf(Cores.VERMELHO_BRIGHT + Cores.NEGRITO + "+ " + artistas + Cores.RESET);

        }

    }
    public void CadastMusicas(){

        System.out.println("Artista: ");
        String nomeArtista = scanner.nextLine();

        nomeF = repository.findByNomeIgnoreCase(nomeArtista);

        if(nomeF.isPresent()){
            System.out.println(Color.CYAN + "N-ISP");


            var artistaN = nomeF.get();
//            System.out.println("Artista já cadastrado! "+nomeF.get());

            System.out.println("Titulo: ");
            String tituloM = scanner.nextLine();

            System.out.println("Album: ");
            String albumM = scanner.nextLine();

            artistaN.adicionarMusica(new Musica(tituloM, albumM));
            repository.save(artistaN);


        }else {
            System.out.println("Artista não encontrado, deseja cadastrar novo artista? (S/n...)");
            String resposta = scanner.nextLine();
            if(resposta.equalsIgnoreCase("s")){

                CadastArtistas();

                System.out.println("\nTitulo: ");
                String tituloMu = scanner.nextLine();

                System.out.println("Album: ");
                String albumMu = scanner.nextLine();

                nomeF = repository.findByNomeIgnoreCase(nome);
                var artistaN = nomeF.get();

                artistaN.adicionarMusica(new Musica(tituloMu, albumMu));
                repository.save(artistaN);

            }else{}
        }


    }
    public void ListMusicas(){
        String musicasList = repository.findAll()
                .stream()
                .flatMap(a -> a.getMusicas().stream())
                .map(Musica::toString)
                .collect(java.util.stream.Collectors.joining("\n"));

        System.out.printf(Cores.VERMELHO_BRIGHT + logo + Cores.RESET + "Lista de musicas:\n" + musicasList);

    }
    public void BuscMusicas(){
        System.out.printf("Nome do Artista: \n");
        String nomeArtista = scanner.nextLine();
        nomeF = repository.findByNomeIgnoreCase(nomeArtista);
        if(nomeF.isPresent()){
            System.out.println(Color.CYAN + "N-ISP");

            var artista = nomeF.get();
            List<Musica> musicaArtista = repository.musicasPorArtista(artista);
            musicaArtista.forEach(System.out::println);

        }else {
            System.out.println(Cores.VERMELHO_BRIGHT + "Artista não encontrado." + Cores.RESET);

        }


    }
    public void DadosArtista(){
        System.out.printf("ChatGPT é pago");

    }
}