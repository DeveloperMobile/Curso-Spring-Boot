package com.developermobile.demoparkapi.web.dto.mapper;

import com.developermobile.demoparkapi.entity.Vaga;
import com.developermobile.demoparkapi.web.dto.VagaCreateDTO;
import com.developermobile.demoparkapi.web.dto.VagaResponseDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class VagaMapper {
    public static Vaga toVaga(VagaCreateDTO dto) {
        return new ModelMapper().map(dto, Vaga.class);
    }

    public static VagaResponseDTO toDTO(Vaga vaga) {
        return new ModelMapper().map(vaga, VagaResponseDTO.class);
    }
}
