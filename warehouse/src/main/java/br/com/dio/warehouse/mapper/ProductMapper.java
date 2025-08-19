package br.com.dio.warehouse.mapper;

import br.com.dio.warehouse.dto.OrderDTO;
import br.com.dio.warehouse.models.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toEntity(OrderDTO dto);
    OrderDTO toDTO(Product entity);
}


