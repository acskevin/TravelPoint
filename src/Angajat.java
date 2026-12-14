public class Angajat extends Persoana {
    private final int idAngajat;
    private String functie;

    public Angajat(int idAngajat, String nume, String prenume, String email, String telefon, String functie){
        super(nume, prenume, email, telefon);
        this.idAngajat = idAngajat;
        this.functie = functie;
    }

    public int getIdAngajat() {
        return idAngajat;
    }

    public String getFunctie() {
        return functie;
    }

    public void setFunctie(String functie) {
        this.functie = functie;
    }

    @Override
    public String getTipPersoana(){
        return "Angajat";
    }

    @Override
    public String toString(){
        return "Angajat ID: " + idAngajat + ", " + super.toString() + ", Functie: " + functie;
    }
}