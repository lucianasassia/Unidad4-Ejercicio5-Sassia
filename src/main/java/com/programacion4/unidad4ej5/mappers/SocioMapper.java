package com.programacion4.unidad4ej5.mappers;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioCreateDTO;
import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioUpdateDTO;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.SocioResponseDTO;
import com.programacion4.unidad4ej5.models.Socio;

public class SocioMapper {

    public static SocioResponseDTO toDto(Socio socio) {
        if (socio == null) {
            return null;
        }
        return new SocioResponseDTO(
                socio.getId(),
                socio.getNombre(),
                socio.getApellido(),
                socio.getEmail(),
                socio.getDni(),
                socio.getTelefono(),
                socio.getAlias(),
                socio.getUrlFoto());
    }

    public static Socio toEntity(SocioCreateDTO dto) {
        if (dto == null) {
            return null;
        }
        Socio socio = new Socio();
        socio.setNombre(dto.getNombre());
        socio.setApellido(dto.getApellido());
        socio.setDni(dto.getDni());
        socio.setEmail(dto.getEmail());
        socio.setFechaNacimiento(dto.getFechaNacimiento());
        socio.setTelefono(dto.getTelefono());
        return socio;
    }

    public static void updateEntityFromDto(SocioUpdateDTO dto, Socio socio) {
        if (dto == null || socio == null) {
            return;
        }
        socio.setAlias(dto.getAlias());
        socio.setUrlFoto(dto.getUrlFoto());
    }
}