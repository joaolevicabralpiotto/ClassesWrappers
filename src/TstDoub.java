
// João Levi Cabral Piotto - a2706997

public class TstDoub {

// 1 - Classe Double - metodo parseDouble().
// 2 - vai transformar um String numerica em um double.
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Double.html.

  public void converterStringParaDouble(String valor){
      System.out.println("\n\ntestando o metodo - converterStringParaDouble");
      double resultado = Double.parseDouble(valor);
      System.out.println("String recebida: " + valor + " convertida para double: " + resultado);

  }

// 1 - Classe Double - metodo max().
// 2 - compara dois valores double e retorna o maior entre eles.
// 3 - Baeldung - Guide to java.lang.Double.

public void comparaMaiorValor(double numero1, double numero2){
    System.out.println("\n\n testando o metodo - comparaMaiorValor");
    double resultado = Double.max(numero1, numero2);
    System.out.println("entre os numeros: " + numero1 + " e " + numero2 + " o numero maior eh: " + resultado);
}








}

