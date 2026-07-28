package models;

public class Login {
    private String  user_name;
    private String password;
    private String tipo_acesso;


    public Login(String user_name, String password, String tipo_acesso) {
        this.user_name = user_name;
        this.password = password;
        this.tipo_acesso = tipo_acesso;
    }


    public String getUser_name() {
        return user_name;
    }

    public String getPassword() {
        return password;
    }

    public String getTipo_acesso() {
        return tipo_acesso;
    }


    @Override
    public String toString() {
        return "User name: " + this.user_name + "Palavra-passe: " + this.password + "Tipo de Acesso: " + this.tipo_acesso;
    }
}
