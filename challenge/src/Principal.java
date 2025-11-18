import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Principal {
    private static final String API_KEY = "3c9d3ea5eeca0c9ca1100b3a"; // Reemplazar con tu API Key
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("****************************************");
        System.out.println("¡Bienvenido al Conversor de Monedas!");
        System.out.println("****************************************\n");

        while (continuar) {
            mostrarMenu();
            int opcion = scanner.nextInt();

            if (opcion == 7) {
                continuar = false;
                System.out.println("\n¡Gracias por usar el Conversor de Monedas!");
                break;
            }

            String monedaOrigen = obtenerCodigoMoneda(opcion);
            if (monedaOrigen == null) {
                System.out.println("Opción inválida. Intente nuevamente.\n");
                continue;
            }

            System.out.print("Ingrese el monto a convertir: ");
            double monto = scanner.nextDouble();

            System.out.println("\nSeleccione la moneda de destino:");
            mostrarMonedasDestino(opcion);
            int opcionDestino = scanner.nextInt();

            String monedaDestino = obtenerCodigoMonedaDestino(opcionDestino);
            if (monedaDestino == null) {
                System.out.println("Opción inválida. Intente nuevamente.\n");
                continue;
            }

            realizarConversion(monedaOrigen, monedaDestino, monto);
            System.out.println();
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("Seleccione la moneda de origen:");
        System.out.println("1. Dólar estadounidense (USD)");
        System.out.println("2. Peso argentino (ARS)");
        System.out.println("3. Real brasileño (BRL)");
        System.out.println("4. Peso colombiano (COP)");
        System.out.println("5. Peso chileno (CLP)");
        System.out.println("6. Boliviano boliviano (BOB)");
        System.out.println("7. Salir");
        System.out.print("Opción: ");
    }

    private static void mostrarMonedasDestino(int opcionExcluir) {
        if (opcionExcluir != 1) System.out.println("1. Dólar estadounidense (USD)");
        if (opcionExcluir != 2) System.out.println("2. Peso argentino (ARS)");
        if (opcionExcluir != 3) System.out.println("3. Real brasileño (BRL)");
        if (opcionExcluir != 4) System.out.println("4. Peso colombiano (COP)");
        if (opcionExcluir != 5) System.out.println("5. Peso chileno (CLP)");
        if (opcionExcluir != 6) System.out.println("6. Boliviano boliviano (BOB)");
        System.out.print("Opción: ");
    }

    private static String obtenerCodigoMoneda(int opcion) {
        return switch (opcion) {
            case 1 -> "USD";
            case 2 -> "ARS";
            case 3 -> "BRL";
            case 4 -> "COP";
            case 5 -> "CLP";
            case 6 -> "BOB";
            default -> null;
        };
    }

    private static String obtenerCodigoMonedaDestino(int opcion) {
        return obtenerCodigoMoneda(opcion);
    }

    private static void realizarConversion(String monedaOrigen, String monedaDestino, double monto) {
        try {
            // Construir el cliente HTTP
            HttpClient client = HttpClient.newHttpClient();

            // Construir la solicitud HTTP
            String url = API_URL + API_KEY + "/latest/" + monedaOrigen;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            // Enviar solicitud y obtener respuesta
            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());

            // Verificar código de estado
            if (response.statusCode() == 200) {
                // Analizar respuesta JSON
                JsonObject jsonResponse = JsonParser.parseString(response.body())
                        .getAsJsonObject();

                // Verificar si la solicitud fue exitosa
                String result = jsonResponse.get("result").getAsString();
                if (result.equals("success")) {
                    // Obtener las tasas de conversión
                    JsonObject conversionRates = jsonResponse
                            .getAsJsonObject("conversion_rates");

                    // Obtener la tasa específica para la moneda destino
                    double tasa = conversionRates.get(monedaDestino).getAsDouble();

                    // Realizar la conversión
                    double montoConvertido = monto * tasa;

                    // Mostrar resultado
                    System.out.println("\n========================================");
                    System.out.printf("%.2f %s equivale a %.2f %s%n",
                            monto, monedaOrigen, montoConvertido, monedaDestino);
                    System.out.printf("Tasa de cambio: 1 %s = %.4f %s%n",
                            monedaOrigen, tasa, monedaDestino);
                    System.out.println("========================================");
                } else {
                    System.out.println("Error en la respuesta de la API");
                }
            } else {
                System.out.println("Error al conectar con la API. Código: "
                        + response.statusCode());
            }

        } catch (Exception e) {
            System.out.println("Error al realizar la conversión: " + e.getMessage());
            System.out.println("Verifique su conexión a Internet y su API Key");
        }
    }
}
