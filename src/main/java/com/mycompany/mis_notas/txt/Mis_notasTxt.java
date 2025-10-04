/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mis_notas.txt;

/**
 *
 * @author USUARIO
 */
import java.io.*;
public class Mis_notasTxt {
//Tarea de la Semana 16: Lectura y escritura de archivos de texto.
    public static void main(String[] args) {
        String archivo = "mis_notas.txt";
                        // === 1. ESCRITURA DEL ARCHIVO DE TEXTO === //
        // Usamos try-with-resources para garantizar que los recursos se cierren automáticamente
        // incluso si ocurre un error (cumple con el requisito de cerrar archivos con .close())
        try (
                // Creamos un FileWriter para escribir caracteres en el archivo
               FileWriter fw = new FileWriter(archivo);
                // Envuelvo el FileWriter en un PrintWriter para usar métodos como println()
               PrintWriter pw = new PrintWriter(fw);
                ){
            // Escribimos la primera nota: aprendizaje de la Semana 14 (funciones con parámetros y retorno)
            pw.println("Semana 14: Aprendi como usar parametros y valores de retorno en funciones.");
            // Escribimos la segunda nota: aprendizaje de la Semana 15 (colecciones de datos)
             pw.println("Semana 15: Trabaje con colecciones como listas y conjuntos para organizar datos.");
             // Escribimos la tercera nota: aprendizaje de la Semana 16 (archivos de texto)
             pw.println("Semana 16: Ahora puedo leer y escribir archivos de texto linea por linea en Java.");
             // Confirmamos en consola que la escritura fue exitosa
             System.out.println("Notas escritas correctamente en el archivo: " + archivo);
             } catch (IOException e) {
                 // Si ocurre un error al escribir (ej. permisos, disco lleno), lo mostramos
                  System.err.println("Error al escribir en el archivo: " + e.getMessage());
                   }
                         // === 2. LECTURA DEL ARCHIVO DE TEXTO === //
                  // Usamos otro bloque try-with-resources para leer el archivo
        try (
                // FileReader abre el archivo para lectura de caracteres
                FileReader fr = new FileReader(archivo);
                 // BufferedReader permite leer el archivo de forma eficiente, línea por línea
                 BufferedReader br = new BufferedReader(fr);
                 ) {
            // Variable para almacenar cada línea leída del archivo
            String linea;
            // Contador para numerar las notas (Nota 1, Nota 2, etc.)
            int numero = 1;
            // Mostramos un separador visual en la consola antes de listar las notas
             System.out.println("\n--- Contenido Archivo Mis Notas ---");
             // Leemos el archivo línea por línea usando el método readLine()
            // readLine() devuelve null cuando llega al final del archivo
              while ((linea = br.readLine()) != null) {
                  // Imprimimos cada línea precedida por "Nota X: "
                   System.out.println("Nota " + numero + ": " + linea);
                   // Incrementamos el contador para la siguiente nota
                 numero++;
                 }
               } catch (IOException e) {
                   // Si ocurre un error al leer (ej. archivo no encontrado), lo mostramos
                   System.err.println("Error al leer el archivo: " + e.getMessage());
            // Nota: Gracias a try-with-resources, los objetos fw, pw, fr y br
            // se cierran automáticamente al salir de sus bloques try,
           // lo que equivale a llamar explícitamente a .close()
        }
              }
        }

