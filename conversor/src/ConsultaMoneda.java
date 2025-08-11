import com.google.gson.Gson;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ConsultaMoneda {
    static String url = "https://v6.exchangerate-api.com/v6/your_api_key/pair/";

    public void ConvertirValor(double valor, String base, String target) {
        Scanner input = new Scanner(System.in);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(java.net.URI.create(url+ base + "/" + target + "/" + valor))
                .build();
        //System.out.println(url+ base + "/" + target + "/" + valor);
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("Respuesta del servidor:");
          //  System.out.println(response.body());
            AmountID amountID = new Gson().fromJson(response.body(), AmountID.class);
            System.out.println(amountID.conversion_rate());
            System.out.println("El valor de " + valor +" "+ base + "/"+ " es " + amountID.conversion_result()  +" " + amountID.target_code());
            input.nextLine();
            //Gson gson = new Gson().fromJson(response.body(), Gson.class);
            //System.out.println(gson.newBuilder().setPrettyPrinting());
        } catch (IOException e) {
            System.err.println("Error de entrada/salida: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("La operación fue interrumpida: " + e.getMessage());
            Thread.currentThread().interrupt(); // Volver a marcar el hilo como interrumpido
        } catch (IllegalArgumentException e) {
            System.err.println("La URL proporcionada no es válida: " + e.getMessage());
        } finally {
            System.out.println("Consulta finalizada, cerrando recursos si es necesario...");
        }


    }
}
