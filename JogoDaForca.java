package AP5.forca;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class JogoDaForca {
    Scanner scanner = new Scanner(System.in);
    BancoDePalavras banco = new BancoDePalavras();
    Set<Character> letrasDigitadas = new HashSet<>();

    char letra;
    char[] resposta;
    String palavra;

    public void jogar() {
        int erros = 0;

        palavra = banco.sortear();
        resposta = new char[palavra.length()];

        for (int i = 0; i < resposta.length; i++) {
            resposta[i] = '_';
        }

        System.out.println("Bem vindo ao game!");

        while (erros < 6) {

            solicitarLetra();

            if (!letrasDigitadas.add(letra)) {
                System.out.println("Letra repetida! Tente outra.");
                continue;
            }

            if (palavra.indexOf(letra) >= 0) {
                atualizarResposta(letra);
                System.out.println("Acertou!");
            } else {
                erros++;
                System.out.println("Errou! Restam: " + (6 - erros) + " tentativas.");
            }

            mostrarResposta();


            if (String.valueOf(resposta).equals(palavra)) {
                System.out.println("Parabéns! Você venceu!");
                break;
            }
        }


        if (erros == 6) {
            System.out.println("Você perdeu! A palavra era: " + palavra);
        }
    }

    public void solicitarLetra() {
        System.out.println("Digite uma letra:");
        letra = scanner.nextLine().charAt(0);
    }

    public void mostrarResposta() {
        for (char c : resposta) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    public void atualizarResposta(char letra) {
        for (int i = 0; i < palavra.length(); i++) {
            if (palavra.charAt(i) == letra) {
                resposta[i] = letra;
            }
        }
    }
}
