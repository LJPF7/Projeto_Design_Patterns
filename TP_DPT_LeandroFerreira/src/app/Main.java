package app;

import models.Quarto;
import models.ReservaQuarto;
import models.Tipologia;
import views.LoginView;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException, InterruptedException {
        LoginView login_view = new LoginView();
        login_view.menuLogin();
    }
}
