package com.srijan.eazypg.pg_property_service.mapper;

import com.srijan.eazypg.pg_property_service.dto.RoomDto;
import com.srijan.eazypg.pg_property_service.dto.RoomResponseDto;
import com.srijan.eazypg.pg_property_service.model.Room;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = ImageUrlMapper.class)
public interface RoomMapper {

    @Mapping(target = "imageUrl", source = "imageUrl", qualifiedByName = "buildImageUrl")
    @Mapping(target = "pgId", source = "pg.id")
    RoomResponseDto toResponseDto(Room room, @Context String gatewayUrl);

    @Mapping(target = "pg", source = "pgId")  // Tells MapStruct to use the mapPgId method
    Room toEntity(RoomDto dto);

    // Custom mapping from pgId → PG
    default com.srijan.eazypg.pg_property_service.model.PG mapPgId(Long pgId) {
        if (pgId == null) return null;
        com.srijan.eazypg.pg_property_service.model.PG pg = new com.srijan.eazypg.pg_property_service.model.PG();
        pg.setId(pgId);
        return pg;
    }
}



