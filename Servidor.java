import java.net.*;
import java.io.*;

public class Servidor {
    public static void main(String[] args) throws IOException {
        ServerSocket servidor = new ServerSocket(5000);
        System.out.println("Esperando cliente...");

        Socket cliente = servidor.accept();
        System.out.println("Cliente conectado");

        BufferedReader entrada = new BufferedReader(
            new InputStreamReader(cliente.getInputStream())
        );
        
        PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true); 

        while (true) {
            String mensaje = entrada.readLine();
            System.out.println("Cliente dice: " + mensaje);

            if (mensaje.equals("salir")) { 
                break;
            }
            
            salida.println("Servidor recibio: " + mensaje); 
        }

        cliente.close();
        servidor.close();
    }
}