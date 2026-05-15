package com.krakedev.Excepciones.Taller.Exepciones;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;


public class LeerContacto {
	 private static final Logger log = LogManager.getLogger(LeerContacto.class);
	    
	    public static void leer() {
	        BufferedReader lector = null;
	        
	        try {
	            lector = new BufferedReader(new FileReader("contactos.txt"));
	            String linea;
	            int numeroLinea = 1;
	            
	            log.info("Leyendo archivo contactos.txt...");
	            
	            while ((linea = lector.readLine()) != null) {
	                System.out.println("Línea " + numeroLinea + ": " + linea);
	                numeroLinea++;
	            }
	            
	            log.info("Lectura completada exitosamente. Total líneas: {}", numeroLinea - 1);
	            
	        } catch (FileNotFoundException e) {
	            // Primer catch: más específico
	            log.error("ERROR ESPECÍFICO: El archivo no fue encontrado - {}", e.getMessage());
	            System.out.println("No se encontró el archivo contactos.txt");
	        } catch (IOException e) {
	            // Segundo catch: más genérico
	            log.error("ERROR GENERAL DE I/O: {}", e.getMessage());
	            System.out.println("⚠️ Error al leer el archivo");
	        } finally {
	            if (lector != null) {
	                try {
	                    lector.close();
	                    log.debug("BufferedReader cerrado correctamente");
	                } catch (IOException e) {
	                    log.error("Error al cerrar el BufferedReader: {}", e.getMessage());
	                }
	            }
	        }
	    }
}
