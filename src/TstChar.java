
// João Levi Cabral Piotto - a2706997

public class TstChar {

// 1 - Classe Character: metodo ToUpperCase().
// 2 - Esse metodo converte um char minusculo em maiusculo.
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Character.html.

    public void converterParaMaiusculo(char c){
        System.out.println("\n\nTestando o metodo - converterParaMaiusculo");
        char resultado = Character.toUpperCase(c);
        System.out.println("\n\nCaractere antes de ir para maiusculo: " + c + " Depois de virar maiusculo: " + resultado);
    }

// 1 -  classe Character: metodo ToLowerCase().
// 2 - esse metodo converte um char minusculo em maiusculo.
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Character.html.

    public void converterParaMinusculo(char c){
        System.out.println("\n\nTestando o metodo - converterParaMinusculo");
        char resultado = Character.toLowerCase(c);
        System.out.println("\n\nCharactere original: " + c + " depois de virar minusculo: " + resultado);
    }


}
