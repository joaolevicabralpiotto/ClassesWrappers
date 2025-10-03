import javax.swing.plaf.TabbedPaneUI;
import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class TstWrap {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opc = 0;

        TstInt tstint = new TstInt();
        TstBool tstbool = new TstBool();
        TstChar tstchar = new TstChar();
        TstDoub tstDoub = new TstDoub();
        TstByte tstbyte = new TstByte();
        TstShort tstShort = new TstShort();
        TstFloat tstFloat = new TstFloat();
        TstLong tstLong = new TstLong();
        String numeroString = "18";
        String numeroString2 = "18.32";
        byte b1 = 10;
        byte b2 = 15;
        short short1 = 13;
        short short2 = 18;



       do{
           System.out.println("\n\n===MENU DE TESTES===\n\n");
           System.out.println("\n1 - TstInt");
           System.out.println("\n2 - TstBool");
           System.out.println("\n3 - TstChar");
           System.out.println("\n4 - TstDoub");
           System.out.println("\n5 - TstByte");
           System.out.println("\n6 - TstShort");
           System.out.println("\n7 - TstFloat");
           System.out.println("\n8 - TstLong");
           System.out.println("\n0 - sair");

           System.out.print("\n\nDIGITE SUA OPCAO");
           opc = sc.nextInt();


            // vou passar numeros aleatorios para as funcoes que pedem parametros numericos.



           switch (opc){
               case 1:
                tstint.converterParaBinario(6);
                tstint.converterParaInt(numeroString);
               break;
               case 2:
                   tstbool.converteStringParaBoolean();
                   tstbool.verificaOperacaoLogica();
               break;
               case 3:
                   tstchar.converterParaMaiusculo('a');
                   tstchar.converterParaMinusculo('A');
               break;
               case 4:
                   tstDoub.comparaMaiorValor(3.4,2.7);
                   tstDoub.converterStringParaDouble(numeroString2);
               break;
               case 5:
                   tstbyte.compararDoisBytes(b1, b2);
                   tstbyte.converterStringParaByte(numeroString);
               break;
               case 6:
                   tstShort.compararDoisShorts(short1, short2);
                   tstShort.converterStringParaShort(numeroString);
               break;
               case 7:
                   tstFloat.somarDoisFloats(123, 54);
                   tstFloat.verificarSeEhInfinito(10/3);
               break;
               case 8:
                   tstLong.converterStringParaLong(numeroString2);
                   tstLong.converterParaBinario(100);
               break;
               default:
                   System.out.println("\no valor informado esta errado\n");
               break;
           }



        }while(opc!=0);



    }
}
