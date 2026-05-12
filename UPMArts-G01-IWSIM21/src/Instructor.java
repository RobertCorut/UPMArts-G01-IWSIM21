public class Instructor extends Usuario {

    private String DNI;
    private String IBAN;

    public Instructor(String nick, String nombre, String correo, String contraseña, String DNI, String IBAN) {
        super(nick, nombre, correo, contraseña);
        this.DNI = DNI;
        this.IBAN = IBAN;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public String getIBAN() {
        return IBAN;
    }

    public void setIBAN(String IBAN) {
        this.IBAN = IBAN;
    }
}
