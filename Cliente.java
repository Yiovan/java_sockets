import java.net.*;
import java.io.*;
import java.util.*;

public class Cliente {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5000);
        Scanner sc = new Scanner(System.in);  

        PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader entrada = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        System.out.println("Cliente:");

        while (true) {
            String mensaje = sc.nextLine();  
            if (mensaje.equals("salir")) {  
                break;
            } else {
                salida.println(mensaje);
                String respuesta = entrada.readLine();
                System.out.println("Servidor dice: " + respuesta);
            }
        }

        socket.close();
    }
}