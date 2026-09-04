package com.cbcbourse.profilinvestisement.mapper;

import com.cbcbourse.profilinvestisement.dto.profilinvestiseur.ProfilInvestisseurRequest;
import com.cbcbourse.profilinvestisement.dto.profilinvestiseur.ProfilInvestisseurResponse;
import com.cbcbourse.profilinvestisement.model.ProfilInvestisseur;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = ClientMapper.class)
public interface ProfilInvestisseurMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "profilResultat", ignore = true)
    @Mapping(target = "scoreTotal", ignore = true)
    @Mapping(target = "dateCreation", ignore = true)
    @Mapping(target = "dateMiseAJour", ignore = true)
    ProfilInvestisseur toEntity(ProfilInvestisseurRequest request);

    ProfilInvestisseurResponse toResponse(ProfilInvestisseur profil);
}
