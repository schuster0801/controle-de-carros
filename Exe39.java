/*
Autor: Rafael Schuster
Data: 09/09/2025
Tema: [ Estacionamento ] Implemente um programa para controlar a entrada e saída de carros de um
estacionamento. O programa deve usar LinkedList<String> para armazenar as placas dos carros e oferecer
um menu com as opções:
1 - Registrar entrada
2 - Registrar saída
3 - Mostrar carros no pátio
0 - Sair
Quando o carro sair, deve ser removido do início da lista, representando o carro mais antigo no pátio.
Desafio: permitir remover um carro específico (placa digitada), mesmo que não esteja no início.
 */
package fonte;

import java.util.LinkedList;
import java.util.Random;
import java.util.Scanner;

public class Exe39 {

    public static void main(String[] args) {

        // variáveis e constantes
        Scanner teclado = new Scanner(System.in);
        LinkedList<String> lista = new LinkedList<>();
        Random aleatorio = new Random();
        int escolha, continuar = 0, index;
        String carro = "", nomeCarro;
        System.out.println("Bem vindo ao gerenciador de Estacionamento!");
        do {
            System.out.println("O que deseja fazer?");
            System.out.println(" 1 - Adicionar um carro\n"
                    + " 2 - Remover um carro\n"
                    + " 3 - Mostrar os Carros estacionados\n"
                    + " 0 - Sair");
            escolha = teclado.nextInt();
            switch (escolha) {
                case 1:
                    System.out.println("Fale a placa do carro que vc quer adicionar na lista: ");
                    if(lista.contains(carro)){
                        System.out.println("O carro ja foi registrado ");
                    }
                    carro = teclado.nextLine();
                    carro = teclado.nextLine();
                    lista.add(carro);
                    System.out.println("A placa do carro " + carro + " foi adicionado no estacionamento");
                    break;
                case 2:
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum carro estacionado");
                    } else if(lista.contains(carro)){
                        System.out.println("Carro ja esta estacionado");
                    }else{
                        System.out.println("Qual carro voce deseja remover?");
                        nomeCarro = teclado.nextLine();
                        nomeCarro = teclado.nextLine();
                        lista.remove(nomeCarro);
                    }
                    break;
                case 3:
                    System.out.println("A lista das placas registradas: ");
                    System.out.println(lista);
                    break;
                case 0:
                    System.out.println("Programa encerrado");
                    continuar = 1;
                    break;
            }
        } while (continuar != 1);

    }
}