
import java.util.ArrayList;
import java.util.List;

public class ControladorUsuario {

    private List<Usuario> listaUsuarios;
    private Usuario usuarioActual;

    public ControladorUsuario() {
        this.listaUsuarios = new ArrayList<>();
        this.usuarioActual = null;
    }

    public boolean validarLogIn(String correo, String psswd) {
        for (Usuario u : listaUsuarios) {
            if (u.getCorreo().equals(correo) && u.getContraseña().equals(psswd)) {
                this.usuarioActual = u;
                return true;
            }
        }
        return false;
    }

    public void procesarRegistro(String nick, String nombre, String correo, String passwd, String DNI) {
        Usuario nuevoUsuario = new PersonaExterna(nick, nombre, correo, passwd, DNI);
        listaUsuarios.add(nuevoUsuario);
    }

    public void modificarNick(String nick) {
        if (this.usuarioActual != null) {
            this.usuarioActual.setNick(nick);
        }
    }

    public void modificarNombre(String nombre) {
        if (this.usuarioActual != null) {
            this.usuarioActual.setNombre(nombre);
        }
    }

    public void modificarContraseña(String passwd) {
        if (this.usuarioActual != null) {
            this.usuarioActual.setContraseña(passwd);
        }
    }

    public void procesarBajaUSR(String correo) {
        listaUsuarios.removeIf(u -> u.getCorreo().equals(correo));
    }

    public void procesarLogOut() {
        this.usuarioActual = null;
    }

    public void procesarRegistroInstructores() {
        // Lógica para registrar instructores
    }

    public void procesarModPrefArtisticas() {
        // Lógica para modificar preferencias
    }

    public boolean validarNick(String nick) {
        return nick != null && !nick.trim().isEmpty();
    }

    public boolean validarNombre(String nombre) {
        return nombre != null && !nombre.trim().isEmpty();
    }

    public boolean validarCorreo(String correo) {
        return correo != null && correo.contains("@");
    }

    public boolean validarPasswd(String passwd) {
        return passwd != null && passwd.length() >= 8;
    }
}
