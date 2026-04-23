import java.time.LocalDate;

public class ValidarFecha {

    public boolean esValida(int dia, int mes, int anio) {
        if (anio < 1) {
            return false;
        }

        if (mes < 1 || mes > 12) {
            return false;
        }

        int diasMaximos = obtenerDiasDelMes(mes, anio);
        if (dia < 1 || diasAfter(hoy)) {
                return false;
            }
        } catch (Exception e) {
            return false;
        }

        return true;
    }


    private boolean esBisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
    }
}