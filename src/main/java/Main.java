import dao.CiudadDAO;
import dao.EstudianteDAO;
import modelos.Ciudad;
import modelos.Estudiante;

public class Main {
    public static void main(String[] args) {

        CiudadDAO reg = new CiudadDAO();
        EstudianteDAO regEST = new EstudianteDAO();

        //reg.guardar(ciudad);
        /*System.out.println("Registro actuales: ");
        for (Ciudad c : reg.listar()) {
            System.out.println(c);
        }*/

        //System.out.println("Registro encontrado: "+ reg.buscar( 3));

        /*reg.eliminar(1);

        System.out.println("Registros despues de eliminar:");
        for (Ciudad c : reg.listar()) {
            System.out.println(c);
        }*/
        /*Ciudad ciudadEditar = reg.buscar(1);

        if (ciudadEditar != null) {
            ciudadEditar.setNombre("Leon");
            ciudadEditar.setDescripcion("Ciudad de Universitaria");
            ciudadEditar.setLatitud(12.43);
            ciudadEditar.setLongitud(-86.88);

            reg.editar(ciudadEditar);
        }*/


        /*Ciudad ciudad = new Ciudad(null, "Leon", "Ciudad Universitaria", 12.43, -86.88);
        reg.guardar(ciudad);

        System.out.println("Registros finales: ");
        for (Ciudad c : reg.listar()) {
            System.out.println(c);
        }*/
        Ciudad ciudad1 = reg.buscar(6);
        if (ciudad1 != null) {
            Estudiante estudiante = new Estudiante(null, "Hendrix", "hendrixag@uamv.edu.ni", "24013755", 3, ciudad1);
            regEST.guardar(estudiante);
            System.out.println("Estudiante guardado con exito");
        } else {
            System.out.println("La ciudad no existe");
        }
    }
}