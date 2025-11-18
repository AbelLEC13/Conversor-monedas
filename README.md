# Conversor de Monedas
Aplicación de consola desarrollada en Java que permite realizar conversiones entre diferentes monedas latinoamericanas y el dólar estadounidense, utilizando tasas de cambio en tiempo real.
 # Características #

Conversión entre 6 monedas diferentes
Tasas de cambio actualizadas en tiempo real
Interfaz de consola interactiva y fácil de usar
Validación de entradas del usuario
Manejo de errores robusto

# Monedas Soportadas #

USD - Dólar estadounidense
ARS - Peso argentino
BRL - Real brasileño
COP - Peso colombiano
CLP - Peso chileno
BOB - Boliviano boliviano

 # Tecnologías Utilizadas #

Java 17 o superior
Gson 2.10.1 - Para el manejo de JSON
HttpClient - Para las peticiones HTTP
ExchangeRate-API - API de tasas de cambio

 # Requisitos Previos #
Antes de ejecutar este proyecto, asegúrate de tener instalado:

Java JDK 17 o superior

Descargar Java


IntelliJ IDEA (opcional pero recomendado)

Descargar IntelliJ IDEA Community Edition


Biblioteca Gson

Puedes descargarla desde Maven Central



 # Configuración #
1. Obtener API Key

Ve a ExchangeRate-API
Crea una cuenta gratuita
Copia tu API Key

2. Configurar el Proyecto

Clona este repositorio:

bashgit clone https://github.com/tu-usuario/conversor-monedas.git
cd conversor-monedas

Abre el proyecto en IntelliJ IDEA
Agrega la biblioteca Gson al proyecto:

Ve a File > Project Structure > Libraries
Haz clic en + y selecciona Java
Busca y selecciona el archivo gson-2.10.1.jar


Reemplaza TU_API_KEY_AQUI en el archivo Principal.java con tu API Key:

javaprivate static final String API_KEY = "tu-api-key-real";
Cómo Ejecutar

Compila el proyecto en IntelliJ IDEA
Ejecuta la clase Principal.java
Sigue las instrucciones en la consola:

Selecciona la moneda de origen
Ingresa el monto a convertir
Selecciona la moneda de destino
¡Observa el resultado de la conversión!



 # ~Ejemplo de Uso~ #
****************************************
¡Bienvenido al Conversor de Monedas!
****************************************

Seleccione la moneda de origen:
1. Dólar estadounidense (USD)
2. Peso argentino (ARS)
3. Real brasileño (BRL)
4. Peso colombiano (COP)
5. Peso chileno (CLP)
6. Boliviano boliviano (BOB)
7. Salir
Opción: 1

Ingrese el monto a convertir: 100

Seleccione la moneda de destino:
2. Peso argentino (ARS)
3. Real brasileño (BRL)
4. Peso colombiano (COP)
5. Peso chileno (CLP)
6. Boliviano boliviano (BOB)
Opción: 3

========================================
100.00 USD equivale a 495.80 BRL
Tasa de cambio: 1 USD = 4.9580 BRL
========================================
 # Estructura del Proyecto #
conversor-monedas/
│
├── src/
│   └── Principal.java          # Clase principal con toda la lógica
│
├── lib/
│   └── gson-2.10.1.jar         # Biblioteca Gson
│
└── README.md                   # Este archivo
 # Funcionamiento Técnico #
HttpClient
Utiliza la clase HttpClient de Java 11+ para realizar peticiones HTTP a la API de manera eficiente y moderna.
HttpRequest
Construye las solicitudes HTTP con los parámetros necesarios, incluyendo la moneda base y la API Key.
HttpResponse
Gestiona las respuestas de la API, verificando códigos de estado y extrayendo el cuerpo de la respuesta.
Gson
Analiza el JSON de respuesta y extrae las tasas de conversión de manera sencilla utilizando JsonParser y JsonObject.
Manejo de Errores
La aplicación maneja diversos escenarios de error:

Problemas de conexión a Internet
API Key inválida
Respuestas no exitosas de la API
Entradas inválidas del usuario
