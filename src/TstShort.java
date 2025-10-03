
// João Levi Cabral Piotto - a2706997

public class TstShort {

// 1 - Classe short: metodo parseShort
// 2 - esse metodo converte uma String numerica em um valor do tipo short
    // nesse metodo tambem ocorre excessoes
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Short.html

   public void converterStringParaShort(String valor){
       System.out.println("\n\n testando o metodo - converterStringParaShort");
       try{
           short resultado = Short.parseShort(valor);
           System.out.println("String recebida: " + valor + " valor convertido: " + resultado);
       }catch (NumberFormatException e){
           System.out.println("ERRO, o valor enviado nao eh aceito");
       }
   }

// 1 - Classe short: metodo compare()
// 2 - esse metodo compara dois valores short e retorna:
    // negativo se o primeiro for menor
    // 0 se o primeiro e o segundo forem iguais
    // positivo se o primeiro for maior
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Short.html

     public void compararDoisShorts(short a, short b){
         System.out.println("\n\n testando o metodo - compararDoisShorts");
         int resultado = Short.compare(a, b);

         if(resultado < 0){
             System.out.println( a + " eh menor que " + b);
         }else if(resultado > 0){
             System.out.println(a + " eh maior que " + b);
         }else{
             System.out.println(a + " e " + b + " sao iguais");
         }

     }

}
