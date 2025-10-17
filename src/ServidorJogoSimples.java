import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class ServidorJogoSimples {
    private static int numeroSecreto; //1 a 100
    private static int tentativas = 5;
    private static String modo ="";



    public static void main(String[] args) throws Exception {
        HttpServer servidor = HttpServer.create(new InetSocketAddress(8080), 0);

        // Instruções iniciais
        servidor.createContext("/", troca -> {
            String tela =     "=====================================================================\n" +
                              "|                    Jogo da Adivinhação                            |\n" +
                              "|                                                                   |\n" +
                              "|            Escolha seu nível de Dificuldade:                      |\n" +
                              "|                                                                   |\n" +
                              "|             Fácil: número entre 1 e 50                            |\n" +
                              "|             Médio: número entre 1 e 100                           |\n" +
                              "|             Díficil: número entre 1 e 500                         |\n" +
                              "|                                                                   |\n" +
                              "|            Utilze isso para selcionar a dificuldade:              |\n" +
                              "|         curl http://localhost:8080/facil(medio/dificil)           |\n" +
                              "=====================================================================\n";
                   enviar(troca, tela);
        });

        servidor.createContext("/facil", troca -> {
            String tela = "=====================================================================\n" +
                          "|                     Jogo da Adivinhação                           |\n" +
                          "|                                                                   |\n" +
                          "|               Você selcionou o Modo Fácil                         |\n" +
                          "|                  número entre 1 e 50                              |\n" +
                          "|                                                                   |\n" +
                          "|             Você terá no máximo 5 tentativas                      |\n" +
                          "|                      Tentativas: 5                                |\n" +
                          "|                                                                   |\n" +
                          "|  Utilze isso para selcionar o chute e adicionar o nome do jogador:|\n" +
                          "|    curl http://localhost:8080/tentar?jogador=Anonimo&chute=10     |\n" +
                          "=====================================================================\n";
            numeroSecreto = new Random().nextInt(50) + 1;
            modo = "facil";
            enviar(troca, tela);
        });

        servidor.createContext("/medio", troca -> {
            String tela = "=====================================================================\n" +
                          "|                     Jogo da Adivinhação                           |\n" +
                          "|                                                                   |\n" +
                          "|               Você selcionou o Modo Médio                         |\n" +
                          "|                  número entre 1 e 100                             |\n" +
                          "|                                                                   |\n" +
                          "|             Você terá no máximo 5 tentativas                      |\n" +
                          "|                      Tentativas: 5                                |\n" +
                          "|                                                                   |\n" +
                          "|  Utilze isso para selcionar o chute e adicionar o nome do jogador:|\n" +
                          "|    curl http://localhost:8080/tentar?jogador=Anonimo&chute=10     |\n" +
                          "=====================================================================\n";
            numeroSecreto = new Random().nextInt(100) + 1;
            modo = "medio";
            enviar(troca, tela);
        });

        servidor.createContext("/dificil", troca -> {
            String tela = "=====================================================================\n" +
                          "|                     Jogo da Adivinhação                           |\n" +
                          "|                                                                   |\n" +
                          "|               Você selcionou o Modo Difícil                       |\n" +
                          "|                  número entre 1 e 500                             |\n" +
                          "|                                                                   |\n" +
                          "|             Você terá no máximo 5 tentativas                      |\n" +
                          "|                      Tentativas: 5                                |\n" +
                          "|                                                                   |\n" +
                          "|  Utilze isso para selcionar o chute e adicionar o nome do jogador:|\n" +
                          "|    curl http://localhost:8080/tentar?jogador=Anonimo&chute=10     |\n" +
                          "=====================================================================\n";
            numeroSecreto = new Random().nextInt(500) + 1;
            modo = "dificil";
            enviar(troca, tela);
        });


        // Tentativa do jogador
        servidor.createContext("/tentar", troca -> {
            String query = troca.getRequestURI().getQuery(); // exemplo: /chute=50&nome=Gustavo
            String resposta = "";

            String[] partes;
            partes = query.split("&");



            String jogador = partes[0].replace("jogador=","");
            int chute = Integer.parseInt(partes[1].replace("chute=",""));

            if (query == null || !query.startsWith("jogador=") || tentativas < 1) {

                if (tentativas <= 1){
                    if (modo.equals("facil")){
                        resposta = "=====================================================================\n" +
                                   "|                     Jogo da Adivinhação                           |\n" +
                                   "|                                                                   |\n" +
                                   "|                       Modo Fácil                                  |\n" +
                                   "|                   número entre 1 e 50                             |\n" +
                                   "|                                                                   |\n" +
                                   "|                       Não foi dessa vez =(                        |\n" +
                                   "|                   Número secreto: "+numeroSecreto+               "|\n" +
                                   "|                                                                   |\n" +
                                   "|               Utilze isso para reniciar o jogo:                   |\n" +
                                   "|             curl http://localhost:8080/reniciar                   |\n" +
                                   "=====================================================================\n";

                    }
                    if (modo.equals("medio")){
                        resposta = "=====================================================================\n" +
                                   "|                     Jogo da Adivinhação                           |\n" +
                                   "|                                                                   |\n" +
                                   "|                       Modo Médio                                  |\n" +
                                   "|                   número entre 1 e 100                            |\n" +
                                   "|                                                                   |\n" +
                                   "|                       Não foi dessa vez =(                        |\n" +
                                   "|                   Número secreto: "+numeroSecreto+               "|\n" +
                                   "|                                                                   |\n" +
                                   "|               Utilze isso para reniciar o jogo:                   |\n" +
                                   "|             curl http://localhost:8080/reniciar                   |\n" +
                                   "=====================================================================\n";

                    }
                    if (modo.equals("dificil")){
                        resposta = "=====================================================================\n" +
                                   "|                     Jogo da Adivinhação                           |\n" +
                                   "|                                                                   |\n" +
                                   "|                       Modo Díficil                                |\n" +
                                   "|                   número entre 1 e 500                            |\n" +
                                   "|                                                                   |\n" +
                                   "|                       Não foi dessa vez =(                        |\n" +
                                   "|                   Número secreto: "+numeroSecreto+               "|\n" +
                                   "|                                                                   |\n" +
                                   "|               Utilze isso para reniciar o jogo:                   |\n" +
                                   "|             curl http://localhost:8080/reniciar                   |\n" +
                                   "=====================================================================\n";
                    }

                }

                if(modo.equals("facil") && tentativas > 0) {
                    resposta = "=====================================================================\n" +
                               "|                     Jogo da Adivinhação                           |\n" +
                               "|                                                                   |\n" +
                               "|                       Modo Fácil                                  |\n" +
                               "|                   número entre 1 e 50                             |\n" +
                               "|                                                                   |\n" +
                               "|                         ERRO !                                    |\n" +
                               "|             INFORME UM CHUTE E O NOME DO JOGADOR                  |\n" +
                               "|                                                                   |\n" +
                               "|                      Por Exemplo:                                 |\n" +
                               "|    curl http://localhost:8080/tentar?jogador=Anonimo&chute=10     |\n" +
                               "=====================================================================\n";
                }
                if(modo.equals("medio") && tentativas > 0) {
                    resposta = "=====================================================================\n" +
                               "|                     Jogo da Adivinhação                           |\n" +
                               "|                                                                   |\n" +
                               "|                       Modo Difícil                                |\n" +
                               "|                   número entre 1 e 100                            |\n" +
                               "|                                                                   |\n" +
                               "|                         ERRO !                                    |\n" +
                               "|             INFORME UM CHUTE E O NOME DO JOGADOR                  |\n" +
                               "|                                                                   |\n" +
                               "|                      Por Exemplo:                                 |\n" +
                               "|    curl http://localhost:8080/tentar?jogador=Anonimo&chute=10     |\n" +
                               "=====================================================================\n";
                }
                if(modo.equals("dificil") && tentativas > 0) {
                    resposta = "=====================================================================\n" +
                               "|                     Jogo da Adivinhação                           |\n" +
                               "|                                                                   |\n" +
                               "|                       Modo Difícil                                |\n" +
                               "|                   número entre 1 e 500                            |\n" +
                               "|                                                                   |\n" +
                               "|                         ERRO !                                    |\n" +
                               "|             INFORME UM CHUTE E O NOME DO JOGADOR                  |\n" +
                               "|                                                                   |\n" +
                               "|                      Por Exemplo:                                 |\n" +
                               "|    curl http://localhost:8080/tentar?jogador=Anonimo&chute=10     |\n" +
                               "=====================================================================\n";
                }



            } else {


                if (chute == numeroSecreto) {
                            if(modo.equals("facil")) {
                                resposta = "=====================================================================\n" +
                                        "|                     Jogo da Adivinhação                           |\n" +
                                        "|                                                                   |\n" +
                                        "|                      Modo Fácil                                   |\n" +
                                        "|                   número entre 1 e 50                             |\n" +
                                        "|                                                                   |\n" +
                                        "|                   Parábens, Você Acertou !                        |\n" +
                                        "|                                                                   |\n" +
                                        "|                                                                   |\n" +
                                        "|               Utilze isso para reniciar o jogo:                   |\n" +
                                        "|             curl http://localhost:8080/reniciar                   |\n" +
                                        "=====================================================================\n";
                            }
                            if(modo.equals("medio")) {
                                resposta = "=====================================================================\n" +
                                        "|                     Jogo da Adivinhação                           |\n" +
                                        "|                                                                   |\n" +
                                        "|                       Modo Médio                                  |\n" +
                                        "|                   número entre 1 e 50                             |\n" +
                                        "|                                                                   |\n" +
                                        "|                   Parábens, Você Acertou !                        |\n" +
                                        "|                                                                   |\n" +
                                        "|                                                                   |\n" +
                                        "|               Utilze isso para reniciar o jogo:                   |\n" +
                                        "|             curl http://localhost:8080/reniciar                   |\n" +
                                        "=====================================================================\n";
                            }
                            if(modo.equals("dificil")) {
                                resposta = "=====================================================================\n" +
                                           "|                     Jogo da Adivinhação                           |\n" +
                                           "|                                                                   |\n" +
                                           "|                       Modo Difícil                                |\n" +
                                           "|                   número entre 1 e 500                            |\n" +
                                           "|                                                                   |\n" +
                                           "|                   Parábens, Você Acertou !                        |\n" +
                                           "|                                                                   |\n" +
                                           "|                                                                   |\n" +
                                           "|               Utilze isso para reniciar o jogo:                   |\n" +
                                           "|             curl http://localhost:8080/reniciar                   |\n" +
                                           "=====================================================================\n";
                    }



                } else if (chute < numeroSecreto) {
                                if(modo.equals("facil")) {

                                    tentativas = tentativas -1;
                                    resposta = "=====================================================================\n" +
                                               "|                      Jogo da Adivinhação                          |\n" +
                                               "|                                                                   |\n" +
                                               "|                  Modo Fácil:número entre 1 e 50                   |\n" +
                                               "|                                                                   |\n" +
                                               "|                   O(a) Jogador(a) " + jogador +                  "|\n" +
                                               "|    chutou o número " + chute + " que é menor que o número secreto |\n" +
                                               "|                    Tentativas: " + tentativas +                  "|\n" +
                                               "|                                                                   |\n" +
                                               "|                     Tente outro valor:                            |\n" +
                                               "|     curl http://localhost:8080/tentar?jogador=Anonimo&chute=10    |\n" +
                                               "=====================================================================\n";
                                }
                                if(modo.equals("medio")) {
                                    tentativas = tentativas -1;
                                    resposta = "=====================================================================\n" +
                                               "|                      Jogo da Adivinhação                          |\n" +
                                               "|                                                                   |\n" +
                                               "|                  Modo Médio:número entre 1 e 100                  |\n" +
                                               "|                                                                   |\n" +
                                               "|                   O(a) Jogador(a) " + jogador +                  "|\n" +
                                               "|    chutou o número " + chute + " que é menor que o número secreto |\n" +
                                               "|                    Tentativas: " + tentativas +                  "|\n" +
                                               "|                                                                   |\n" +
                                               "|                     Tente outro valor:                            |\n" +
                                               "|     curl http://localhost:8080/tentar?jogador=Anonimo&chute=10    |\n" +
                                               "=====================================================================\n";
                                }
                                if(modo.equals("dificil")) {
                                    tentativas = tentativas -1;
                                    resposta = "=====================================================================\n" +
                                               "|                      Jogo da Adivinhação                          |\n" +
                                               "|                                                                   |\n" +
                                               "|                  Modo Difícil:número entre 1 e 500                |\n" +
                                               "|                                                                   |\n" +
                                               "|                   O(a) Jogador(a) " + jogador +                  "|\n" +
                                               "|    chutou o número " + chute + " que é menor que o número secreto |\n" +
                                               "|                    Tentativas: " + tentativas +                  "|\n" +
                                               "|                                                                   |\n" +
                                               "|                     Tente outro valor:                            |\n" +
                                               "|     curl http://localhost:8080/tentar?jogador=Anonimo&chute=10    |\n" +
                                               "=====================================================================\n";

                                }



                } else if (chute > numeroSecreto){
                                if (modo.equals("facil")){
                                    tentativas--;
                                    resposta =  "=====================================================================\n" +
                                                "|                      Jogo da Adivinhação                          |\n" +
                                                "|                                                                   |\n" +
                                                "|                  Modo Fácil:número entre 1 e 50                   |\n" +
                                                "|                                                                   |\n" +
                                                "|                   O(a) Jogador(a) "+jogador+                     "|\n" +
                                                "|       chutou o número "+chute +" que é maior que o número secreto |\n" +
                                                "|                    Tentativas: "+tentativas +                    "|\n" +
                                                "|                                                                   |\n" +
                                                "|                     Tente outro valor:                            |\n" +
                                                "|     curl http://localhost:8080/tentar?jogador=Anonimo&chute=10    |\n" +
                                                "=====================================================================\n";


                                }
                                if (modo.equals("medio")){
                                    tentativas--;
                                    resposta =  "=====================================================================\n" +
                                                "|                      Jogo da Adivinhação                          |\n" +
                                                "|                                                                   |\n" +
                                                "|                  Modo Médio:número entre 1 e 100                  |\n" +
                                                "|                                                                   |\n" +
                                                "|                   O(a) Jogador(a) "+jogador+                     "|\n" +
                                                "|       chutou o número "+chute +" que é maior que o número secreto |\n" +
                                                "|                    Tentativas: "+tentativas +                    "|\n" +
                                                "|                                                                   |\n" +
                                                "|                     Tente outro valor:                            |\n" +
                                                "|     curl http://localhost:8080/tentar?jogador=Anonimo&chute=10    |\n" +
                                                "=====================================================================\n";
                                }
                                if (modo.equals("dificil")){
                                    tentativas--;
                                    resposta =  "=====================================================================\n" +
                                                "|                      Jogo da Adivinhação                          |\n" +
                                                "|                                                                   |\n" +
                                                "|                  Modo Difícil:número entre 1 e 500                |\n" +
                                                "|                                                                   |\n" +
                                                "|                   O(a) Jogador(a) "+jogador+                     "|\n" +
                                                "|       chutou o número "+chute +" que é maior que o número secreto |\n" +
                                                "|                    Tentativas: "+tentativas +                    "|\n" +
                                                "|                                                                   |\n" +
                                                "|                     Tente outro valor:                            |\n" +
                                                "|     curl http://localhost:8080/tentar?jogador=Anonimo&chute=10    |\n" +
                                                "=====================================================================\n";

                                }


                }



                }

            enviar(troca, resposta);
        });

        // Reiniciar jogo
        servidor.createContext("/reiniciar", troca -> {

            tentativas = 5;
            System.out.println("Novo jogo iniciado! Número secreto redefinido.");


            String tela =     "=====================================================================\n" +
                              "|                     Jogo da Adivinhação                           |\n" +
                              "|                                                                   |\n" +
                              "|            Escolha seu nível de Dificuldade:                      |\n" +
                              "|                                                                   |\n" +
                              "|             Fácil: número entre 1 e 50                            |\n" +
                              "|             Médio: número entre 1 e 100                           |\n" +
                              "|             Díficil: número entre 1 e 50                          |\n" +
                              "|                                                                   |\n" +
                              "|            Utilze isso para selcionar a dificuldade:              |\n" +
                              "|         curl http://localhost:8080/facil(medio/dificil)           |\n" +
                              "=====================================================================\n";
            enviar(troca, tela);
        });

        servidor.start();
        System.out.println("Servidor rodando em http://localhost:8080/");
    }

    private static void enviar(HttpExchange troca, String resposta) throws java.io.IOException {
        byte[] bytes = resposta.getBytes(StandardCharsets.UTF_8);
        troca.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
        troca.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = troca.getResponseBody()) {
            os.write(bytes);
        }
    }
}
