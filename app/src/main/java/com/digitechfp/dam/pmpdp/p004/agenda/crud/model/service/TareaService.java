package com.digitechfp.dam.pmpdp.p004.agenda.crud.model.service;

import com.digitechfp.dam.pmpdp.p004.agenda.crud.model.domain.Tarea;

public class TareaService {

    public void validar(Tarea tarea) throws Exception {
        if (tarea.getNombreTarea() == null || tarea.getNombreTarea().isBlank())
        {
            //throw new RuntimeException("El nombre de la tarea debe estar informado");
            throw new Exception("El nombre de la tarea debe estar informado");
        }

    }
}
