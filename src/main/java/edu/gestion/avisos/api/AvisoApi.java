package edu.gestion.avisos.api;

import edu.gestion.avisos.data.dto.PeticionAviso;
import edu.gestion.avisos.data.dto.RespuestaAviso;
import edu.gestion.avisos.logic.AvisoGestor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/avisos")
public class AvisoApi {

    private final AvisoGestor gestor;

    public AvisoApi(AvisoGestor gestor) {
        this.gestor = gestor;
    }

    @PostMapping("/envio")
    public ResponseEntity<RespuestaAviso> emitir(@RequestBody PeticionAviso peticion) {
        return ResponseEntity.ok(gestor.emitirAviso(peticion));
    }

    @GetMapping
    public ResponseEntity<List<RespuestaAviso>> listar() {
        return ResponseEntity.ok(gestor.listarTodos());
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<RespuestaAviso> consultar(@PathVariable String codigo) {
        return ResponseEntity.ok(gestor.buscarPorCodigo(codigo));
    }
}
