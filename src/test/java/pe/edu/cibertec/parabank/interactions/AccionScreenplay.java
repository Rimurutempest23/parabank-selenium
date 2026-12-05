package pe.edu.cibertec.parabank.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import java.util.function.Consumer;

public final class AccionScreenplay {
    public static Performable ejecutar(Consumer<Actor> accion) {
        return new Performable() {
            @Override
            public <T extends Actor> void performAs(T actor) {
                accion.accept(actor);
            }
        };
    }
    private AccionScreenplay() { }
}
