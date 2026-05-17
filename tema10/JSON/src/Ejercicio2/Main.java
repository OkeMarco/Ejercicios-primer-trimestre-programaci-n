package Ejercicio2;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;



public class Main {
    public static Double mediaVehiculos(Vehiculo [] vehiculo) {
        int total = vehiculo.length;
        double acumulado = 0;
        for(int i = 0; i < total; i++){
            acumulado= acumulado + vehiculo[i].getPrecio();
        }
        return acumulado/total;
    }
    public static void main(String[] args) {
        ObjectMapper objectMapper = new ObjectMapper();
//        int[] anios={2016, 2017, 2018,2019,2020};
//        int contador=1;
//        int contador1=0;
//        int contador2=0;
//        int contador3=0;
//        int contador4=0;
            int contador2016=0;
            int contador2017=0;
            int contador2018=0;
            int contador2019=0;
            int contador2020=0;
        try {
        Vehiculo[] vehiculo= objectMapper.readValue(new File("C:\\descargas\\vehiculo.json"), Vehiculo[].class);

//            System.out.println("Datos del vehiculo: ");
//            for(Vehiculo v:vehiculo){
//                System.out.println(v);
//            }
//            for(Vehiculo v:vehiculo){
//                for(int i=0;i<anios.length;i++){
//                    if(anios[i]==v.getAnio()){
//                        contador++;
//                    }
//                    System.out.println(contador);
//                }
//            }
            for (Vehiculo v : vehiculo) {
                System.out.println(v);

//                switch(Vehiculo.class.cast(v).getAnio()) {
//                    case 2016:
//                        contador2016++;
//                        break;
//                    default:
//                        break;
//                }

                switch(v.getAnio()) {
                    case 2016:
                        contador2016++;
                        break;
                    case 2017:
                        contador2017++;
                        break;
                    case 2018:
                        contador2018++;
                        break;
                    case 2019:
                        contador2019++;
                        break;
                    case 2020:
                        contador2020++;
                        break;
                    default:
                        break;
                }
            }

            System.out.println("Coches del 2016: " + contador2016);
            System.out.println("Coches del 2017: " + contador2017);
            System.out.println("Coches del 2018: " + contador2018);
            System.out.println("Coches del 2019: " + contador2019);
            System.out.println("Coches del 2020: " + contador2020);

            mediaVehiculos(vehiculo);
            double media = mediaVehiculos(vehiculo);
            System.out.println(media);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
