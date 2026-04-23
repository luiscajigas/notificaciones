package edu.gestion.avisos.logic;

import edu.gestion.avisos.data.dto.*;
import edu.gestion.avisos.data.model.*;
import edu.gestion.avisos.data.model.enums.EstadoComunicacion;
import edu.gestion.avisos.data.repository.ComunicacionRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AvisoGestorImpl implements AvisoGestor {

    private final ComunicacionRepositorio repositorio;

    public AvisoGestorImpl(ComunicacionRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    @Transactional
    public RespuestaAviso emitirAviso(PeticionAviso peticion) {
        Comunicacion entidad = transformarPeticion(peticion);

        entidad.setFechaCreacion(LocalDateTime.now());
        entidad.setEstadoAviso(EstadoComunicacion.ENVIADO);
        entidad.procesarEnvio();

        return mapearARespuesta(repositorio.save(entidad));
    }

    @Override
    public List<RespuestaAviso> listarTodos() {
        return repositorio.findAll().stream()
                .map(this::mapearARespuesta)
                .collect(Collectors.toList());
    }

    @Override
    public RespuestaAviso buscarPorCodigo(String codigo) {
        return repositorio.findByIdentificador(codigo)
                .map(this::mapearARespuesta)
                .orElseThrow(() -> new RuntimeException("Aviso no encontrado con id: " + codigo));
    }

    private Comunicacion transformarPeticion(PeticionAviso dto) {
        if (dto instanceof PeticionEmail e) {
            ComunicacionEmail mail = new ComunicacionEmail();
            completarBase(mail, e);
            mail.setTitulo(e.getAsunto());
            mail.setCorreoDestino(e.getDireccionEmail());
            return mail;
        } else if (dto instanceof PeticionSms s) {
            ComunicacionSms sms = new ComunicacionSms();
            completarBase(sms, s);
            sms.setNumeroCelular(s.getCelular());
            sms.setEmpresaTelefonia(s.getOperador());
            return sms;
        } else if (dto instanceof PeticionMovil m) {
            ComunicacionMovil app = new ComunicacionMovil();
            completarBase(app, m);
            app.setIdDispositivo(m.getIdTerminal());
            app.setVersionApp(m.getVersion());
            return app;
        }
        throw new IllegalArgumentException("Modalidad desconocida");
    }

    private void completarBase(Comunicacion c, PeticionAviso p) {
        c.setIdentificador(p.getIdentificador());
        c.setDestinatario(p.getDestinatario());
        c.setContenido(p.getContenido());
        c.setTipoEvento(p.getTipoEvento());
    }

    private RespuestaAviso mapearARespuesta(Comunicacion c) {
        String info = "";
        String canal = "";

        if (c instanceof ComunicacionEmail m) {
            canal = "EMAIL";
            info = "Asunto: " + m.getTitulo() + " | Destino: " + m.getCorreoDestino();
        } else if (c instanceof ComunicacionSms s) {
            canal = "SMS";
            info = "Cel: " + s.getNumeroCelular() + " | Operador: " + s.getEmpresaTelefonia();
        } else if (c instanceof ComunicacionMovil v) {
            canal = "APP";
            info = "Terminal: " + v.getIdDispositivo() + " | Ver: " + v.getVersionApp();
        }

        return new RespuestaAviso(
                c.getId(),
                c.getIdentificador(),
                c.getDestinatario(),
                c.getContenido(),
                c.getFechaCreacion(),
                c.getEstadoAviso(),
                c.getTipoEvento(),
                canal,
                info);
    }
}
