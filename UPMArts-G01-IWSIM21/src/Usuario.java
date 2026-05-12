public abstract class Usuario {

    private String nick;
    private String nombre;
    private String correo;
    private String contraseña;


    public Usuario(String nick, String nombre, String correo, String contraseña) {
        this.nick = nick;
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
    }


    public String getNick() {
        return nick;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContraseña() {
        return contraseña;
    }


    public void setNick(String n) {
        this.nick = n;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String c) {
        this.correo = c;
    }

    public void setContraseña(String cont) {
        this.contraseña = cont;
    }
}

