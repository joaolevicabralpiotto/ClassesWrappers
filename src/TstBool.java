
// João Levi Cabral Piotto - a2706997

public class TstBool {

// 1 - Classe Boolean: metodo parseBoolean().
// 2 - este metodo e utilizado para converter uma String em um valor booleano,
// ele vai retornar true se o valor da String for "True" e false para o resto.
// 3 - https://docs.oracle.com/javase/8/docs/api/java/lang/Boolean.html.

    public void converteStringParaBoolean(){
        System.out.println("\n\ntestando o metodo - converterStringParaBoolean\n");
        String textoVerdadeiro = "True";
        String textoFalso = "qualquer outra coisa";

        boolean resultado1 = Boolean.parseBoolean(textoVerdadeiro);
        boolean resultado2 = Boolean.parseBoolean(textoFalso);

        System.out.println("\n\nA conversao da String: " + textoVerdadeiro + "resultou em: " + resultado1);
        System.out.println("\n\nA conversao da String: " + textoFalso + "resultou em: " + resultado2);
    }

// 1 - Classe Boolean: metodo logicalAnd().
// 2 - Esse metodo vai realizar a operacao logica and/e entre dois valores booleanos, se os dois
// forem verdadeiro, vai resultar em true, caso contrario qualquer outra maneira resulta em false
// 3 - GeeksforGeeks - Java Boolean logicalAnd() Method.

    public void verificaOperacaoLogica(){
        System.out.println("\n\ntestando o metodo - verificaOperacaoLogica\n");

        boolean resultado1 = Boolean.logicalAnd(true, false );
        System.out.println("\n\no resultado de true + false, gera um valor logico: " + resultado1);

        boolean resultado2 =  Boolean.logicalAnd(true, true);
        System.out.println("\n\no resultado de true + true, gera um valor logico: " + resultado2);

    }




}
