import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Scanner;

public class HybridEncryptionExample {
    public static void main(String[] args) {
        try {
            Scanner teclado = new Scanner(System.in);


            System.out.println("Introduce el mensaje a cifrar:");
            String mensaje = teclado.nextLine();


            String claveString = "estaClaveEsSegura"; // 16 bytes
            SecretKeySpec clave = new SecretKeySpec(claveString.substring(0, 16).getBytes(), "AES");


            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, clave);


            byte[] mensajeCifradoBytes = cipher.doFinal(mensaje.getBytes());


            String mensajeCifradoTexto = Base64.getEncoder().encodeToString(mensajeCifradoBytes);


            System.out.println("Mensaje original: " + mensaje);
            System.out.println("Mensaje cifrado: " + mensajeCifradoTexto);

        } catch (Exception e) {
            System.out.println("Error durante el cifrado: " + e.getMessage());
            e.printStackTrace();
        }
    }
}