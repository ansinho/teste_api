package com.techitems.mapper;

import com.techitems.dto.TechItemRequestDTO;
import com.techitems.dto.TechItemResponseDTO;
import com.techitems.model.TechItem;
import org.springframework.stereotype.Component;

@Component
public class TechItemMapper {
    
    public TechItem toEntity(TechItemRequestDTO dto) {
        return TechItem.builder()
                .name(dto.getName())
                .brand(dto.getBrand())
                .model(dto.getModel())
                .price(dto.getPrice())
                .description(dto.getDescription())
                .quantity(dto.getQuantity())
                .category(dto.getCategory())
                .build();
    }
    
    public TechItemResponseDTO toResponseDTO(TechItem entity) {
        return TechItemResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .brand(entity.getBrand())
                .model(entity.getModel())
                .price(entity.getPrice())
                .description(entity.getDescription())
                .quantity(entity.getQuantity())
                .category(entity.getCategory())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
    
    public void updateEntity(TechItem entity, TechItemRequestDTO dto) {
        entity.setName(dto.getName());
        entity.setBrand(dto.getBrand());
        entity.setModel(dto.getModel());
        entity.setPrice(dto.getPrice());
        entity.setDescription(dto.getDescription());
        entity.setQuantity(dto.getQuantity());
        entity.setCategory(dto.getCategory());
    }
}
