
// João Levi Cabral Piotto - a2706997

public class TstByte {

// 1 - Classe byte - metodo parseByte().
// 2 - esse metodo vai converter uma String numerica em um byte. se for um valor invalido, ocorre excessao.
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Byte.html

    public void converterStringParaByte(String valor){
        System.out.println("\n\n testando metodo - converterStringParaByte");
        try{
        byte resultado = Byte.parseByte(valor);
            System.out.println("String recebida: " + valor + " byte convertido: " + resultado);
        }catch(NumberFormatException e){
            System.out.println("ERRO, O VALOR NAO EH UM VALOR VALIDO PARA BYTE");
        }
    }

// 1 - Classe byte - metodo compare();
// 2 - Este metodo compara dois valores byte. Retorna:
    //  - valor negativo se o primeiro foi menor,
    //  - zero se forem iguais,
    //  - valor positivo se o primeiro for maior.
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Byte.html

    public void compararDoisBytes(byte a, byte b){
        System.out.println("\n\ntestando o metodo - compararDoisBytes");
        int resultado = Byte.compare(a, b);

        if (resultado < 0){
            System.out.println(a + " eh menor que " + b);
        }else if(resultado > 0 ){
            System.out.println(a + " eh maior que " + b);
        }
       else {
            System.out.println( a + " e " + b + " sao iguais ");
        }
    }


}
