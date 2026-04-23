package edu.gestion.avisos.logic;

import edu.gestion.avisos.data.dto.PeticionAviso;
import edu.gestion.avisos.data.dto.RespuestaAviso;
import java.util.List;

public interface AvisoGestor {
    RespuestaAviso emitirAviso(PeticionAviso peticion);
    List<RespuestaAviso> listarTodos();
    RespuestaAviso buscarPorCodigo(String codigo);
}
