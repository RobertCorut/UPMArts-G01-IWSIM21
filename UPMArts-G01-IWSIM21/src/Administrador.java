public class Administrador extends Usuario {

    private Integer telefono;

    public Administrador(String nick, String nombre, String correo, String contraseña, Integer telefono) {
        super(nick, nombre, correo, contraseña);
        this.telefono = telefono;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }
}
