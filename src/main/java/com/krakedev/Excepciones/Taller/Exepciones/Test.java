package com.krakedev.Excepciones.Taller.Exepciones;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Test {
	 private static final Logger log = LogManager.getLogger(Test.class);
	    
	    public static void main(String[] args) {
	        
	        
	        // Prueba 1: Teléfono inválido
	    	
	        System.out.println("PRUEBA 1: Teléfono inválido");
	        procesarContacto("Ana", "Martínez", "123");
	        
	        System.out.println("PRUEBA 2: Teléfono válido ");
	        procesarContacto("María", "Gómez", "0981234567");
	        
	    }
	    
	    public static void procesarContacto(String nombre, String apellido, String telefono) {
	        try {
	            ValidarContacto.validarTelefono(telefono);         
	           System.out.println("Teléfono válido, guardando contacto...");
	            GuardarContacto.guardar(nombre, apellido, telefono);
	            System.out.println("Mostrando los contactos guardados");
	            LeerContacto.leer();     
	            log.info("Proceso completado exitosamente para: ", nombre, apellido);	            
	        } catch (IllegalArgumentException e) {
	            log.error("No se pudo guardar el contacto ", e.getMessage());
	            System.out.println("El contacto NO fue guardado debido a teléfono inválido");
	        } catch (Exception e) {
	            log.error("Error inesperado: ", e.getMessage());
	        }
	    }
}
