/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.agendatelefonica;

import ec.edu.ups.agendatelefonica.newpackage.OperadoraTelefonica;
import ec.edu.ups.agendatelefonica.newpackage.Persona;
import ec.edu.ups.agendatelefonica.newpackage.Telefono;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;


/**
 *
 * @author jimenez
 */
public class AgendaTelefonica {

    public static void main(String[] args) {
         
        //Date FechaNacimientoUno = new Date(2000, 0, 15);
       // Persona personaUno = new Persona("010101", "Pepito Perez", FechaNacimientoUno );
        //OperadoraTelefonica operadoraUno = new OperadoraTelefonica(1, "Claro");
        //Telefono telefonoUno = new Telefono (909152963, "Movil", personaUno, operadoraUno);
        
        
       /* System.out.println("Nombre: "+ personaUno.getNombre());
        System.out.println("Cedula: "+ personaUno.getCedula());
        System.out.println("Fecha de Nacimiento: "+ personaUno.getFechaNacimiento());
        System.out.println("Número Celular: " + telefonoUno.getNumero());
        System.out.println("Tipo: " + telefonoUno.getTipo());
        System.out.println("Codigo Operadora: "+ operadoraUno.getCodigo());
        System.out.println("Nombre Operadora: "+ operadoraUno.getNombre());*/
        //System.out.println("Datos de telfono uno:" + telefonoUno.toString());
        //polimorfismo:
        //puedo modificar algo de mi clase padre
        //o sobre escritura de metodos, la clase padre es la clase object, los metodos de la clase 
        //objerct son lo que yo no cree , todas las clases heredan de object 
        //hash code : codigo unico que tienen todas las clases 
        
        //MANEJO DE LISTAS EN JAVA 
      /*  ArrayList<OperadoraTelefonica> operadoras = new ArrayList();
        Scanner entrada = new Scanner(System.in);
        String continuar = "N";
        
        do {
            System.out.println("Ingrese el codigo de la operadora:");
             int codigo= entrada.nextInt();
            System.out.println("ingresar el nombre de la operadora:");
            String nombre = entrada.next();
            
            OperadoraTelefonica operadora = new OperadoraTelefonica();
            operadora.setCodigo(codigo);
            operadora.setNombre(nombre);
            operadoras.add(operadora);

            
            
            System.out.println("Desea ingresar el nombre de otra operadora:?(S/N");
            continuar = entrada.next();
            
        }while(continuar.equalsIgnoreCase("S"));
        
        for (OperadoraTelefonica operadorita : operadoras){
            System.out.println(operadorita);
        }
        //for(int i = 0; i< 5; i++){
            //personas.
            
        //}
        /*Menu
        1. resgistar contactos(implementar )
        2. registaer operadoras(impremejtar)
        3. registar telefonos(no implemntar)// no hacer solo dejar la opccion 
        4. Salir 
        
        subri a github (public el enlace en teams
        */

        Scanner entrada = new Scanner(System.in);

        ArrayList<Persona> personas = new ArrayList<>();
        ArrayList<OperadoraTelefonica> operadoras = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Registrar persona");
            System.out.println("2. Registrar operadora");
            System.out.println("3. Mostrar personas");
            System.out.println("4. Mostrar operadoras");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();

            if (opcion == 1) {

                System.out.print("Ingrese cedula: ");
                String cedula = entrada.next();

                System.out.print("Ingrese nombre: ");
                String nombre = entrada.next();

                Date fecha = new Date(); // básico (como en clase)

                Persona p = new Persona(cedula, nombre, fecha);
                personas.add(p);

                System.out.println("Persona registrada");

            } else if (opcion == 2) {

                System.out.print("Ingrese codigo: ");
                int codigo = entrada.nextInt();

                System.out.print("Ingrese nombre: ");
                String nombre = entrada.next();

                OperadoraTelefonica op = new OperadoraTelefonica();
                op.setCodigo(codigo);
                op.setNombre(nombre);

                operadoras.add(op);

                System.out.println("Operadora registrada");

            } else if (opcion == 3) {

                System.out.println("\n--- PERSONAS ---");
                for (Persona p : personas) {
                    System.out.println(p);
                }

            } else if (opcion == 4) {

                System.out.println("\n--- OPERADORAS ---");
                for (OperadoraTelefonica op : operadoras) {
                    System.out.println(op);
                }
            }

        } while (opcion != 5);

        System.out.println("Programa finalizado");
    }
}
// prueba de git 
// pa subir 