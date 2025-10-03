
// João Levi Cabral Piotto - a2706997

public class TstInt{

// 1 - Classe integer: metodo toBinaryString().
// 2 - esse metodo recebe um numero inteiro e exibe ele em formato de String binaria.
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Integer.html.

public void converterParaBinario(int numero){
    System.out.println("\n\ntestando o metodo - converterParaBinario\n");
    String resultadoBinario = Integer.toBinaryString(numero);
    System.out.println("O numero " + numero + " em binario e " + resultadoBinario);
}

// 1 - Classe integer: metodo parseInt().
// 2 - Esse metodo recebe um String numerica e retorna seu valor em int.
// 3 - referencia https://docs.oracle.com/javase/8/docs/api/java/lang/Integer.html.

public void converterParaInt(String numero){
    System.out.println("\n\ntestando o metodo - converterParaInt\n");
    int resultadoInt = Integer.parseInt(numero);
    System.out.println("\n\n resultado da conversao da string para int: " + resultadoInt);
}



}
