package com.developermobile.demoparkapi.web.dto.mapper;

import com.developermobile.demoparkapi.entity.Cliente;
import com.developermobile.demoparkapi.web.dto.ClienteCreateDTO;
import com.developermobile.demoparkapi.web.dto.ClienteResponseDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ClienteMapper {
    public static Cliente toCliente(ClienteCreateDTO dto) {
        return new ModelMapper().map(dto, Cliente.class);
    }

    public static ClienteResponseDTO toDTO(Cliente cliente) {
        return new ModelMapper().map(cliente, ClienteResponseDTO.class);
    }
}
