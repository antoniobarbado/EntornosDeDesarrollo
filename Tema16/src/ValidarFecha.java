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

    private int obtenerDiasDelMes(int mes, int anio) {
        switch (mes) {
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
        }
    }

    private boolean esBisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
    }
}