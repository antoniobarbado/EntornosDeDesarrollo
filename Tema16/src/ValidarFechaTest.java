
public class ValidarFechaTest {

    public static void main(String[] args) {
        ValidarFecha vf = new ValidarFecha();
        
        System.out.println("--- INICIANDO PRUEBAS UNITARIAS ---");

        
        comprobar(vf.esValida(15, 5, 2020), true, "Fecha valida estandar");

        
        comprobar(vf.esValida(10, 13, 2023), false, "Mes 13 (invalido)");

        
        comprobar(vf.esValida(31, 4, 2023), false, "Abril con 31 dias (invalido)");

        
        comprobar(vf.esValida(29, 2, 2024), true, "Febrero bisiesto 2024");

        
        comprobar(vf.esValida(29, 2, 2023), false, "Febrero 29 en año no bisiesto (invalido)");

        
        comprobar(vf.esValida(1, 1, 2030), false, "Fecha año 2030 (futura)");

        System.out.println("--- PRUEBAS FINALIZADAS ---");
    }

    private static void comprobar(boolean resultado, boolean esperado, String descripcion) {
        if (resultado == esperado) {
            System.out.println("[OK] " + descripcion);
        } else {
            System.err.println("[FAIL] " + descripcion + " (Esperado: " + esperado + ", Obtenido: " + resultado + ")");
        }
    }
}