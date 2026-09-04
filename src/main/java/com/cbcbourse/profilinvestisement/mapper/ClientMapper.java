package com.cbcbourse.profilinvestisement.mapper;

import com.cbcbourse.profilinvestisement.dto.client.ClientRequest;
import com.cbcbourse.profilinvestisement.dto.client.ClientResponse;
import com.cbcbourse.profilinvestisement.model.Client;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    Client toEntity(ClientRequest request);

    ClientResponse toResponse(Client client);

    void updateEntity(ClientRequest request, @MappingTarget Client client);
}
