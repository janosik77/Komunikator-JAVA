package komunikator.klient;

import komunikator.klient.observer.Observer;
import java.io.BufferedReader;
import java.io.IOException;

// Klasa uruchamia wątek, który odbiera odpowiedzi serwera i przekazuje je do obserwatorów.
public class ServerHandler extends Thread {

    private BufferedReader in;
    public ServerHandler( BufferedReader in){
        this.in = in;
    }

    public void run() {

        String response;
        try {
            while ((response = in.readLine()) != null) {

                Observer.getInstance().promptSubscribers(response);

                synchronized (this) {
                    this.notify();
                }
            }
        } catch (IOException ex) {
            System.out.println("Server disconnected");
        }
    }
}
