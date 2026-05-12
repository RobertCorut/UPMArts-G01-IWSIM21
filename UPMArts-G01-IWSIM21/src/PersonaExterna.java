
public class PersonaExterna extends Usuario {

    private String DNI;
    private Preferencia[] preferencias;

    public PersonaExterna(String nick, String nombre, String correo, String contraseña, String DNI) {
        super(nick, nombre, correo, contraseña);
        this.DNI = DNI;
        this.preferencias = new Preferencia[3];
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public Preferencia[] getPreferencias() {
        return preferencias;
    }

    public void setPreferencias(Preferencia[] preferencias) {
        this.preferencias = preferencias;
    }
}