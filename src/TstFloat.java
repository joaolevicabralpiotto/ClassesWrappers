
// João Levi Cabral Piotto - a2706997

public class TstFloat {

// 1 - Classe float: metodo isInfinite().
// 2 - esse metodo verifica se um numero float eh infinito(- inf ou + inf).
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Float.html

    public void verificarSeEhInfinito(float valor){
        System.out.println("\n\n testando o metodo - inInfinite()");
        boolean resultado = Float.isFinite(valor);

        if(resultado){
            System.out.println("O valor " +  valor + " eh infinito ");
        }else {
            System.out.println("o valor " + valor + " nao eh infinito " );
        }
    }

// 1 - Classe float: metodo sum().
// 2 - esse metodo retorna a soma de dois valores float
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Float.html

    public void somarDoisFloats(float a, float b){
        System.out.println("\n\ntestando o metodo - somarDoisFloats");
        float resultado = Float.sum(a, b);
        System.out.println("soma de " + a + " + " + b + " = " + resultado);

    }







}
