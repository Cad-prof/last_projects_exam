package com.esi.library.ejb;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class LivreIndisponibleException extends Exception {
    public LivreIndisponibleException(Long livreId) {
        super("Le livre " + livreId + " n'est pas disponible.");
    }
}
