package com.krakedev.Excepciones.Taller.Exepciones;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.FileWriter;
import java.io.IOException;

public class GuardarContacto {
private static final Logger log = LogManager.getLogger(GuardarContacto.class);
    
    public static void guardar(String nombre, String apellido, String telefono) {
        FileWriter escritor = null;
        
        try {
          
            escritor = new FileWriter("contactos.txt", true);
            
 
            escritor.write(nombre + "\n");
            escritor.write(apellido + "\n");
            escritor.write(telefono + "\n");
            escritor.write("---\n");  
            
            log.info("Contacto guardado exitosamente: {} {} - {}", nombre, apellido, telefono);
            
        } catch (IOException e) {
            log.error("Error al guardar el contacto: {}", e.getMessage());
        } finally {
            if (escritor != null) {
                try {
                    escritor.close();
                    log.debug("Archivo cerrado correctamente");
                } catch (IOException e) {
                    log.error("Error al cerrar el archivo: {}", e.getMessage());
                }
            }
        }
    }
}
