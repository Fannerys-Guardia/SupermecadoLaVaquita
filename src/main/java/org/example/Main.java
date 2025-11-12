package org.example;

import java.util.ArrayList;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {


        ArrayList<HashMap<String, Object>> empleados= new ArrayList<>();
        ArrayList<HashMap<String, Object>> productos= new ArrayList<>();

        //Asigno un diccionario
        HashMap<String,Object> empleado1 = new HashMap<>();
        HashMap<String,Object> empleado2 = new HashMap<>();
        HashMap<String,Object> empleado3 = new HashMap<>();
        HashMap<String,Object> empleado4 = new HashMap<>();
        HashMap<String,Object> empleado5 = new HashMap<>();

        HashMap<String,Object> producto1 = new HashMap<>();
        HashMap<String,Object> producto2 = new HashMap<>();
        HashMap<String,Object> producto3 = new HashMap<>();
        HashMap<String,Object> producto4 = new HashMap<>();
        HashMap<String,Object> producto5 = new HashMap<>();

        empleado1.put("Id",5);
        empleado1.put("Nombre","pacho");
        empleado1.put("Cargo","Empacador");
        empleado1.put("Salario", 2000000);

        empleado2.put("Id",5);
        empleado2.put("Nombre","pacho");
        empleado2.put("Cargo","Empacador");
        empleado2.put("Salario", 2000000);

        empleado3.put("Id",5);
        empleado3.put("Nombre","pacho");
        empleado3.put("Cargo","Empacador");
        empleado3.put("Salario", 2000000);

        empleado4.put("Id",5);
        empleado4.put("Nombre","pacho");
        empleado4.put("Cargo","Empacador");
        empleado4.put("Salario", 2000000);

        empleado5.put("Id",5);
        empleado5.put("Nombre","pacho");
        empleado5.put("Cargo","Empacador");
        empleado5.put("Salario", 2000000);

        empleados.add(empleado1);
        empleados.add(empleado2);
        empleados.add(empleado3);
        empleados.add(empleado4);
        empleados.add(empleado5);

        System.out.println(empleados);


        producto1.put("id",6);
        producto1.put("nombre","Manuel");
        producto1.put("preciounitario",4500);
        producto1.put("Cantidad", 100);

        producto2.put("id",6);
        producto2.put("nombre","Manuel");
        producto2.put("preciounitario",4500);
        producto2.put("Cantidad", 100);

        producto3.put("id",6);
        producto3.put("nombre","Manuel");
        producto3.put("preciounitario",4500);
        producto3.put("Cantidad", 100);

        producto4.put("id",6);
        producto4.put("nombre","Manuel");
        producto4.put("preciounitario",4500);
        producto4.put("Cantidad", 100);

        producto5.put("id",6);
        producto5.put("nombre","Manuel");
        producto5.put("preciounitario",4500);
        producto5.put("Cantidad", 100);

        productos.add(producto1);
        productos.add(producto2);
        productos.add(producto3);
        productos.add(producto4);
        productos.add(producto5);

        System.out.println(productos);




    }
}
