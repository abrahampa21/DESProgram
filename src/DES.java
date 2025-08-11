import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Scanner;
/**
 *
 * @author Abraham
 */
public class DES {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        String textoOriginal = obtenerTexto(scanner);
        SecretKey secretKey = generarClave();
        mostrarClave(secretKey);

        String textoCifrado = cifrarTexto(textoOriginal, secretKey);
        System.out.println("Texto Cifrado: " + textoCifrado);

        if (preguntarDescifrar(scanner)) {
            descifrarTexto(scanner, textoCifrado);
        }
        
        scanner.close();
    }

    // Función para obtener el texto del usuario
    private static String obtenerTexto(Scanner scanner) {
        System.out.print("Ingrese el texto a cifrar: ");
        return scanner.nextLine();
    }

    // Función para generar la clave DES
    private static SecretKey generarClave() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("DES");
        return keyGenerator.generateKey();
    }

    // Función para mostrar la clave generada en formato Base64
    private static void mostrarClave(SecretKey secretKey) {
        String claveBase64 = Base64.getEncoder().encodeToString(secretKey.getEncoded());
        System.out.println("Clave generada (guárdela para descifrar): " + claveBase64);
    }

    // Función para cifrar el texto
    private static String cifrarTexto(String textoOriginal, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance("DES");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] textoCifrado = cipher.doFinal(textoOriginal.getBytes());
        return Base64.getEncoder().encodeToString(textoCifrado);
    }

    // Función para preguntar si desea descifrar el texto
    private static boolean preguntarDescifrar(Scanner scanner) {
        System.out.print("Desea descifrar el texto? (s/n): ");
        String opcion = scanner.nextLine();
        return opcion.equalsIgnoreCase("s");
    }

    // Función para descifrar el texto
    private static void descifrarTexto(Scanner scanner, String textoCifrado) throws Exception {
        System.out.print("Ingrese la clave para descifrar: ");
        String claveUsuario = scanner.nextLine();

        SecretKey secretKeyDescifrado = convertirClave(claveUsuario);
        String textoDescifrado = descifrarTextoConClave(textoCifrado, secretKeyDescifrado);

        System.out.println("Texto Descifrado: " + textoDescifrado);
    }

    // Función para convertir la clave ingresada en objeto SecretKey
    private static SecretKey convertirClave(String claveBase64) {
        byte[] decodedKey = Base64.getDecoder().decode(claveBase64);
        return new SecretKeySpec(decodedKey, 0, decodedKey.length, "DES");
    }

    // Función para descifrar el texto usando la clave proporcionada
    private static String descifrarTextoConClave(String textoCifrado, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance("DES");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] textoDescifrado = cipher.doFinal(Base64.getDecoder().decode(textoCifrado));
        return new String(textoDescifrado);
    }
}
