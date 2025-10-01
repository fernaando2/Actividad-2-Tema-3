📋 Proyecto PSP - Procesamiento de Texto 🎉
¡Hola! 🚀 Este proyecto contiene tres aplicaciones en Java que procesan texto de forma encadenada usando tuberías (). Cada una está en su propio proyecto, compilada como .jar, y se ejecutan de manera independiente pero conectadas. 🛠️💻
📦 Proyectos y Descripción 🌟

lectorTexto 📖

📂 Ruta: C:\Users\FERNA\Desktop\Primer Trimestre\PSP\LectorTexto
🎯 Lee un archivo entrada.txt línea por línea y lo envía a la salida estándar.
⚠️ Si el archivo no existe, muestra un error y termina. 😱


filtraLineas 🔍

📂 Ruta: C:\Users\FERNA\Desktop\Primer Trimestre\PSP\FiltraLineas
🎯 Recibe líneas de la entrada estándar y filtra solo las que tienen más de 20 caracteres. 📏
🚀 Las envía a la salida estándar para el siguiente paso.


contadorPalabras ✂️

📂 Ruta: C:\Users\FERNA\Desktop\Primer Trimestre\PSP\ContadorPalabras
🎯 Cuenta el número total de palabras (separadas por espacios) de las líneas recibidas. ➕
📤 Muestra el resultado final.



🛠️ Requisitos 💾

💻 JDK 8 o superior instalado.
🖥️ Entorno: IntelliJ IDEA, NetBeans o Eclipse (o terminal).
📄 Archivo entrada.txt con contenido de prueba (ejemplo abajo).

📥 Instalación y Compilación 🛑

🌐 Clona o copia los proyectos en sus directorios.
🔧 Compila cada archivo .java:

cd C:\Users\FERNA\Desktop\Primer Trimestre\PSP\LectorTexto
javac src\main\java\lectorTexto.java
Repite para FiltraLineas y ContadorPalabras.


🏭 Crea los .jar:

jar cvfe lectorTexto.jar lectorTexto -C src/main/java . (en cada proyecto).


✅ Verifica con dir *.jar en cada directorio.

🚀 Ejecución Individual 🎮

lectorTexto 📖

Comando: java -jar "LectorTexto\lectorTexto.jar"
🎬 Salida: Contenido de entrada.txt.


filtraLineas 🔍

Comando: echo -e "Corto\nLargo texto" | java -jar "FiltraLineas\filtraLineas.jar"
🎬 Salida: Solo "Largo texto".


contadorPalabras ✂️

Comando: echo -e "Hola mundo" | java -jar "ContadorPalabras\contadorPalabras.jar"
🎬 Salida: Total de palabras: 2.



🔗 Ejecución con Tubería 🚀

📍 Desde C:\Users\FERNA\Desktop\Primer Trimestre\PSP:
textjava -jar "LectorTexto\lectorTexto.jar" | java -jar "FiltraLineas\filtraLineas.jar" | java -jar "ContadorPalabras\contadorPalabras.jar"

🎯 Salida esperada (con entrada.txt):
textTotal de palabras: 19

📝 Nota: Asegúrate de que entrada.txt esté en LectorTexto o usa una ruta absoluta en lectorTexto.java.

📄 Ejemplo de entrada.txt 🌱
textEste es un texto corto. 🌱
Este es un texto mucho más largo que contiene más de veinte caracteres. 🌳
Otra línea corta aquí. 🌱
Una línea muy extensa que también supera los veinte caracteres en longitud. 🌳
📸 Capturas Sugeridas 📸

🖼️ Compilación de .jar (salida de jar).
🖼️ Ejecución individual de cada .jar.
🖼️ Tubería completa con salida.

⚠️ Notas Importantes ⚡

🚫 Interbloqueo/Inanición: El diseño evita problemas usando BufferedReader para procesamiento secuencial. ✅
⏰ Fecha: Creado el 01/10/2025 a las 10:04 AM CEST. 🕡
💡 Consejo: Usa rutas absolutas si hay problemas con entrada.txt. 🌐

🙌 Contribuciones y Contacto 🤝

😄 ¡Proyecto completado con éxito!
