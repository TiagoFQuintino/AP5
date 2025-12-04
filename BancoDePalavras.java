package AP5.forca;

import java.util.Random;

public class BancoDePalavras {

    String[] palavras;

    BancoDePalavras(){
        this.palavras = new String[]{
                "prato", "tempo", "caderno", "mesa", "futebol"
        };
    }

    String sortear(){
        Random random = new Random();
        int indice = random.nextInt(this.palavras.length);
        return palavras[indice];
    }
}
