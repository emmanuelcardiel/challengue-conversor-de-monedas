import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Conversor {

    public static void main(String[] args) throws Exception {

        String apiKey = "f87a86f49c178b1466d556da";
        String url = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/USD";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        // Convertir respuesta a JSON
        JsonElement elemento = JsonParser.parseString(response.body());
        JsonObject json = elemento.getAsJsonObject();

        JsonObject tasas = json.getAsJsonObject("conversion_rates");

        Scanner lectura = new Scanner(System.in);

        int opcion = 0;

        while (opcion != 7) {

            exibirMenu();
            opcion = lectura.nextInt();

            if (opcion == 7) {
                System.out.println("Programa finalizado");
                break;
            }

            System.out.println("Ingrese la cantidad de dinero:");
            double cantidad = lectura.nextDouble();

            double resultado = 0;

            switch (opcion) {

                case 1:
                    resultado = cantidad * tasas.get("ARS").getAsDouble();
                    System.out.println("USD → ARS: " + resultado);
                    break;

                case 2:
                    resultado = cantidad / tasas.get("ARS").getAsDouble();
                    System.out.println("ARS → USD: " + resultado);
                    break;

                case 3:
                    resultado = cantidad * tasas.get("BRL").getAsDouble();
                    System.out.println("USD → BRL: " + resultado);
                    break;

                case 4:
                    resultado = cantidad / tasas.get("BRL").getAsDouble();
                    System.out.println("BRL → USD: " + resultado);
                    break;

                case 5:
                    resultado = cantidad * tasas.get("COP").getAsDouble();
                    System.out.println("USD → COP: " + resultado);
                    break;

                case 6:
                    resultado = cantidad / tasas.get("COP").getAsDouble();
                    System.out.println("COP → USD: " + resultado);
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    public static void exibirMenu() {

        System.out.println();
        System.out.println("*******************************************");
        System.out.println("Sea bienvenido/a al Conversor de Moneda");
        System.out.println();
        System.out.println("1) Dólar → Peso argentino");
        System.out.println("2) Peso argentino → Dólar");
        System.out.println("3) Dólar → Real brasileño");
        System.out.println("4) Real brasileño → Dólar");
        System.out.println("5) Dólar → Peso colombiano");
        System.out.println("6) Peso colombiano → Dólar");
        System.out.println("7) Salir");
        System.out.println("Elija una opción válida:");
    }
}
//        JsonElement elemento = JsonParser.parseString(response.body());
//        JsonObject json = elemento.getAsJsonObject();
//
//        JsonObject tasas = json.getAsJsonObject("conversion_rates");
//
//        double mxn = tasas.get("MXN").getAsDouble();
//        double ars = tasas.get("ARS").getAsDouble();
//
//        System.out.println("USD → MXN: " + mxn);
//        System.out.println("USD → ARS: " + ars);

//        JsonElement elemento = JsonParser.parseString(response.body());
//        JsonObject json = elemento.getAsJsonObject();
//
//        JsonObject tasas = json.getAsJsonObject("conversion_rates");
//
//        double ars = tasas.get("ARS").getAsDouble();
//        double brl = tasas.get("BRL").getAsDouble();
//        double cop = tasas.get("COP").getAsDouble();
//
//        System.out.println("USD → ARS: " + ars);
//        System.out.println("USD → BRL: " + brl);
//        System.out.println("USD → COP: " + cop);
//    }
