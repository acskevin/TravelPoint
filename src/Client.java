public class Client extends Persoana {
    private final int idClient;

    public Client(int idClient, String nume, String prenume, String email, String telefon){
        super(nume, prenume, email, telefon);
        this.idClient = idClient;
    }

    public int getIdClient() {
        return idClient;
    }

    @Override
    public String getTipPersoana(){
        return "Client";
    }

    @Override
    public String toString(){
        return "Client ID: " + idClient + ", " + super.toString();
    }
}