package com.krakedev.Excepciones.Taller.Exepciones;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ValidarContacto {
private static final Logger log = LogManager.getLogger(ValidarContacto.class);
    public static void validarTelefono(String telefono) throws IllegalArgumentException {
    	
        log.debug("Validando teléfono:", telefono);
        
        if (telefono == null || telefono.length() != 10) {
            String mensaje = "Teléfono inválido: '" + telefono + 
                            "' debe tener exactamente 10 dígitos (El telefono tiene " + 
                            telefono.length() + " dígitos)";
            log.error(mensaje);
            throw new IllegalArgumentException(mensaje);  
        }
        log.info("Teléfono válido: {}", telefono);
    }
}
