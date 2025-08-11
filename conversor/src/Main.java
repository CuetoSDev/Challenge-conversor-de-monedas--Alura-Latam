import java.util.HashMap;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static double valor=0;
    static HashMap <Integer, String> targets = new HashMap<Integer, String>();
    static HashMap <Integer, String> bases = new HashMap<Integer, String>();
    ConsultaMoneda consultaMoneda = new ConsultaMoneda();
    static String message= """
//            ********************************
            Bienvenido al conversor de monedas:
            1) Dólar >> Peso argentino
            2) Peso argentino >> Dólar
            3) Dólar >> Real brasileño
            4) Real brasileño >> Dólar
            5) Dólar >> Peso colombiano
            6) Peso colombiano >> Dólar
            7) Salir
            
            Elija una opción válida:
            ********************************
            """;

    public static void main(String[] args) {
        ConsultaMoneda consultaMoneda = new ConsultaMoneda();
        int opcion = 0;
        Scanner input = new Scanner(System.in);
        //inicializando valores para ahorrar switches
        bases.put(1, "USD");
        bases.put(2, "ARS");
        bases.put(3, "USD");
        bases.put(4, "BRL");
        bases.put(5, "USD");
        bases.put(6, "COP");
        targets.put(1, "ARS");
        targets.put(2, "USD");
        targets.put(3, "BRL");
        targets.put(4, "USD");
        targets.put(5, "COP");
        targets.put(6, "USD");
        do{
            System.out.println(message);
            opcion=input.nextInt();
            if(opcion==7){
                System.out.println("Hasta pronto ...");
            }
            else if(opcion>7 || opcion <1){
                System.out.println("Selecciona una opcion correcta ");
            }
            else{
                System.out.println("Ingrese el monto que desea consultar:");
                valor = input.nextDouble();
                consultaMoneda.ConvertirValor(valor, bases.get(opcion), targets.get(opcion));
            }
        }while(opcion!=7);
    }
}