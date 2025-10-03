
// João Levi Cabral Piotto - a2706997

public class TstLong {

// 1 - Classe long: metodo parseLong()
// 2 - esse metodo vai converter uma String numerica em um valor do tipo long e caso ocorra erro, resultara em excessao.
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Long.html

     public void converterStringParaLong(String valor){
         System.out.println("\n\n testando o metodo - converterStringParaLong");
         try{
             long resultado = Long.parseLong(valor);
             System.out.println("String recebida: " + valor + " depois de ser convertida para long: " + resultado);
         }catch (NumberFormatException e){
             System.out.println("ERRO, nao eh um valor valido para long");
         }
     }

// 1 - Classe Long: metodo toBinaryString().
// 2 - esse metodo vai converter um valor long em sua representacao binaria em String.
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Long.html.

     public void converterParaBinario(long valor){
         System.out.println("\n\n testando o metodo - converterParaBinario");
         String binario = Long.toBinaryString(valor);
         System.out.println("valor: " + valor + " depois de ser convertido para binario: " + binario);
     }










}
