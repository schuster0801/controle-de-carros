/*
Autores: Gabriel Faleiro e Rafael Schuster
Data: 13/05/2025
Tema: Jogo: Missão no Multiverso
*/
package Fonte;

import java.util.Scanner;

public class teste {

    public static void main(String[] args) {
        // VARIÁVEIS
        Scanner teclado = new Scanner(System.in);
        int escolha, escolhaPortal, escolha1, escolha2, escolha3, escolha4, escolha5;
        int perdeu = 0;
        String nome;

        // LÓGICA
        System.out.println("Caro jogador, seja bem-vindo! Qual é o seu nome?");
        nome = teclado.nextLine();
        System.out.println("Parece que você encontrou um dispositivo misterioso no laboratório de informática.");
        System.out.println("O que você faz com ele? (1 - Mexe, 2 - Não mexe)");
        escolha = teclado.nextInt();

        if (escolha == 1 || escolha == 2) {
            if (escolha == 1) {
                System.out.println("Você aperta um botão e surgem três portais na sua frente.");
                System.out.println("Qual você entra? (1 - Escola Cyberpunk, 2 - Escola de Magia Caótica, 3 - Escola Pós-Apocalíptica)");
                escolhaPortal = teclado.nextInt();

                switch (escolhaPortal) {
                    case 1: // Cyberpunk
                        System.out.println("Seja bem-vindo à escola Cyberpunk!");
                        System.out.println("Você começa a andar pelos corredores e encontra duas portas, uma à esquerda e outra à direita.");
                        System.out.println("A porta da esquerda possui um painel de controle, e a da direita possui um barulho estranho, parecem robôs.");
                        System.out.println("Qual você deseja entrar? (1 - Esquerda, 2 - Direita)");
                        escolha1 = teclado.nextInt();

                        if (escolha1 == 1 || escolha1 == 2) {
                            if (escolha1 == 1) {
                                System.out.println("Você entrou e a porta se fechou.");
                                System.out.println("Uma luz se acendeu no meio da sala, era um painel.");
                                System.out.println("O painel travado controlava as portas, você deseja tentar consertá-lo? (1 - Sim, 2 - Não)");
                                escolha2 = teclado.nextInt();

                                if (escolha2 == 1) {
                                    System.out.println("Você hackeou o sistema e as portas se abriram.");
                                    System.out.println("Você segue pelo corredor e encontra uma porta.");
                                } else {
                                    System.out.println("Você ficou preso e foi pego pelo diretor. GAME OVER");
                                    perdeu = 1;
                                }

                            } else {
                                System.out.println("Você entra na sala e vê vários drones nas mesas.");
                                System.out.println("Você tropeça em um fio e os drones ligam.");
                                System.out.println("Os drones apontam lasers na sua direção. Você corre ou tenta desligá-los? (1 - Correr, 2 - Desligar)");
                                escolha3 = teclado.nextInt();

                                if (escolha3 == 2) {
                                    System.out.println("Você pensa o que pode fazer para desligá-los e percebe que há alguns fios no fundo da sala.");
                                    System.out.println("Você corre entre os drones e chega até os fios: um vermelho e outro azul.");
                                    System.out.println("Qual você deseja cortar? (1 - Vermelho, 2 - Azul)");
                                    escolha4 = teclado.nextInt();

                                    if (escolha4 == 2) {
                                        System.out.println("Você corta o fio certo e os drones se desligam.");
                                        System.out.println("Você segue pelo corredor e encontra uma porta.");
                                    } else {
                                        System.out.println("Você corta o fio errado e os drones te pegam. GAME OVER");
                                        perdeu = 1;
                                    }

                                } else {
                                    System.out.println("Você tenta fugir mas é pego pelos drones. GAME OVER");
                                    perdeu = 1;
                                }
                            }
                        }

                        if (perdeu == 0) {
                            System.out.println("A porta está fechada, e ao seu lado há um painel com três fios.");
                            System.out.println("Você precisa cortar um dos fios para que a porta se abra.");
                            System.out.println("Qual dos três fios você escolhe? (1 - Vermelho, 2 - Azul, 3 - Preto)");
                            escolha5 = teclado.nextInt();

                            switch (escolha5) {
                                case 1:
                                    System.out.println("Você corta o fio errado e um alçapão se abre embaixo de você.");
                                    System.out.println("Você cai na sala dos servidores que só o diretor tem acesso.");
                                    System.out.println("Você foi pego pelo diretor. GAME OVER");
                                    break;
                                case 2:
                                    System.out.println("Você corta o fio errado e dispara os alarmes.");
                                    System.out.println("Você foi pego pelos guardas. GAME OVER");
                                    break;
                                case 3:
                                    System.out.println("Você corta o fio correto e a porta se abre.");
                                    System.out.println("Você entra na porta. Parabéns!");
                                    break;
                                default:
                                    System.out.println("Você tenta encontrar outra saída, mas é pego pelos guardas. GAME OVER");
                                    break;
                            }
                        }
                        break;

                    case 2: // Magia
                        System.out.println("Seja bem-vindo à escola de magia caótica!");
                        System.out.println("Você chega na escola e um aluno te presenteia com uma bebida estranha.");
                        System.out.println("Você experimenta a bebida e acaba desmaiando.");
                        System.out.println("Ao acordar, você percebe que está em uma sala subterrânea embaixo da escola.");
                        System.out.println("Você começa a caminhar e procura um jeito de sair.");
                        System.out.println("Você encontra dois livros, um de poções e um de feitiços.");
                        System.out.println("Qual deles você pega? (1 - Poções, 2 - Feitiços)");
                        escolha1 = teclado.nextInt();

                        if (escolha1 == 1) {
                            System.out.println("Você lê o livro e aprende a ficar intangível por um curto período de tempo.");
                            System.out.println("Você atravessa as paredes e retorna à escola.");
                        } else if (escolha1 == 2) {
                            System.out.println("Você lê o livro e aprende o feitiço de explosão.");
                            System.out.println("Você abre caminho até a escola.");
                        } else {
                            System.out.println("Você não encontra a saída e fica preso. GAME OVER");
                        }
                        break;

                    case 3: // Pós-apocalíptica
                        System.out.println("Seja bem-vindo à escola pós-apocalíptica!");
                        System.out.println("Essa parte da história ainda está em desenvolvimento...");
                        break;

                    default:
                        System.out.println("Você não entra no portal, chuta o dispositivo e volta para a aula.");
                        break;
                }

            } else {
                System.out.println("Você continua a caminho do banheiro.");
            }

        } else {
            System.out.println("Você não viu o dispositivo.");
        }

        
    }
}


