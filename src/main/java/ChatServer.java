import java.io.*;
import java.net.*;
import java.util.*;

//klasa w której będziemy pamiętali informacje o
//kolejnym kliencie łączącym się z serwerem
//w większej aplikacji klasa ta powinna być obszerniejsza

class OpisKlienta {
    PrintWriter wyjscie;
    String nazwa;
    OpisKlienta(String nazwa, PrintWriter wyjscie) {
        this.nazwa = nazwa;
        this.wyjscie = wyjscie;
    }
    //przesyłanie informacji od innego klienta
    synchronized void piszKlientowi(String nadawca, String wiadomosc) {
        wyjscie.println(nadawca + ": " + wiadomosc);
    }
}
//klasa będąca wątkiem obsługującym konkretnego klienta

class ObslugaKlienta extends Thread {
    private Socket socket;
    private BufferedReader wejscie;
    private PrintWriter wyjscie;
    private OpisKlienta opis;
    //kontener w którym zapamiętam informacje
    //o wszystkich aktywnych klientach
    //jako że jest static każdy klient ma do niego dostęp
    static HashSet<OpisKlienta> klienci = new HashSet<OpisKlienta>();
    //konstruktor otwarcie wejscie i wyjscia
    public ObslugaKlienta(Socket socket) throws IOException {
        this.socket = socket;
        wejscie = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
        wyjscie = new PrintWriter( new BufferedWriter(
                new OutputStreamWriter(
                        socket.getOutputStream())), true);
//z automatycznym opróżnianiem bufora
    }

    public void powiedzWszystkim(String nazwa, String wiadomosc){
        Iterator iterator = klienci.iterator();
        OpisKlienta nastepny;
        while (iterator.hasNext()) {
            nastepny = (OpisKlienta)iterator.next();
            nastepny.piszKlientowi(nazwa, wiadomosc);
        }
    }
    void wypiszKlientow() {
        Iterator iterator = klienci.iterator();
        OpisKlienta nastepny;
        wyjscie.println("W tej chwili rozmawia "
                + klienci.size() + " osób");
        wyjscie.println("*******************************");
        while (iterator.hasNext()) {
            nastepny = (OpisKlienta) iterator.next();
            wyjscie.println(nastepny.nazwa);
        }
        wyjscie.println("*******************************");
    }
    public void run() {
        //UWAGA: w tej funkcji powinno znaleźć się mnóstwo
        //oddzielnych bloków try - catch zapewniających poprawność
        //działania serwera. Obsługujących takie sytuacje jak np.
        //nieoczekiwane przerwanie połączenia z klientem.
        //Uproszczenie zastosowano z powodu chęci przedstawienia
        //zasad działania serwera w sposób najprostszy.
        String nazwaKlienta=null;
        try { //pytam o nazwę
            wyjscie.println("Podaj nazwe: > ");
            nazwaKlienta = wejscie.readLine();
            //oznajmiam pojawienie się nowego klienta
            System.out.println("Zalogował sie: " + nazwaKlienta);
            powiedzWszystkim("..:::..", "Zalogował sie: "
                    + nazwaKlienta);
            //zapisuję tego klienta do kontenera i wypisuję jego zawartość
            opis = new OpisKlienta(nazwaKlienta, wyjscie);
            klienci.add(opis);
            wypiszKlientow();
            //czytam info od klienta i przesyłam innym
            while (true) {
                String info = wejscie.readLine();
                if (info.equals("KONIEC")) {
                    System.out.println("Wylogował sie: "
                            + nazwaKlienta);
                    powiedzWszystkim("..:::..", "Wylogował sie: "
                            + nazwaKlienta);
                    klienci.remove(opis);
                    wejscie.close();
                    wyjscie.close();
                    socket.close();
                    break;
                }
                powiedzWszystkim(nazwaKlienta, info);
            }
        } catch (Exception e) {}
    }
}
public class ChatServer {
    static final int PORT = 12345;
    public static void main(String[] args) throws IOException {
        ServerSocket s = new ServerSocket(PORT);
        System.out.println("Serwer wystartowal");
        try {
            while (true) {
                Socket socket = s.accept();
                System.out.println("Zglosil sie nowy klient");
                try {
                    new ObslugaKlienta(socket).start();
                } catch (IOException e) { socket.close(); }
            }
        }
        finally { s.close(); }
    }
}
