# EA4 - Cafetería: descuentos (Java, Swing, JDBC)

Estructura: `src/modelo` (Producto, Bebida, Comida) · `src/descuentos` (ReglaDescuento, CalculadoraDescuento, ReglaPorMonto, ServicioDescuento) · `src/datos` (ConexionBD) · `src/vista` (VentanaPrincipal).

## Compilar y ejecutar
Descargue `sqlite-jdbc-*.jar` (https://github.com/xerial/sqlite-jdbc/releases) en la carpeta del proyecto.

Linux/Mac:
    mkdir out && javac -encoding UTF-8 -d out $(find src -name "*.java")
    java -cp "out:sqlite-jdbc.jar" vista.VentanaPrincipal

Windows:
    mkdir out
    dir /s /b src\*.java > fuentes.txt
    javac -encoding UTF-8 -d out @fuentes.txt
    java -cp "out;sqlite-jdbc.jar" vista.VentanaPrincipal

Sin el .jar la app abre igual y muestra el error del driver en el JTextArea.
