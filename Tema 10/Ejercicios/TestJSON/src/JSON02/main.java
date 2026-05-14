package JSON02;



import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class main {

    public static void main(String[] args) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            int año2016 = 0;
            int año2017 = 0;
            int año2018 = 0;
            int año2019 = 0;
            int año2020 = 0;
            int año2021 = 0;

            vehiculo[] objVehiculo = objectMapper.readValue(new File("C:\\BASURA\\vehiculo.json"), vehiculo[].class);
            System.out.println("Datos del vehiculo:");
            for (int i = 0; i < objVehiculo.length; i++) {

                switch (objVehiculo[i].getAnio()) {

                    case 2016:
                        año2016++;
                        break;
                    case 2017:
                        año2017++;
                        break;
                    case 2018:
                        año2018++;
                        break;
                    case 2019:
                        año2019++;
                        break;
                    case 2020:
                        año2020++;
                        break;
                    case 2021:
                        año2021++;
                        break;
                    default:
                }




            }
            System.out.println("Hay " + año2016 + " vehiculos del año 2016");
            System.out.println("Hay " + año2017 + " vehiculos del año 2017");
            System.out.println("Hay " + año2018 + " vehiculos del año 2018");
            System.out.println("Hay " + año2019 + " vehiculos del año 2019");
            System.out.println("Hay " + año2020 + " vehiculos del año 2020");
            System.out.println("Hay " + año2021 + " vehiculos del año 2021");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }

}



