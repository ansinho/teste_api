package com.techitems.service;

import com.techitems.dto.TechItemRequestDTO;
import com.techitems.dto.TechItemResponseDTO;
import com.techitems.exception.ResourceNotFoundException;
import com.techitems.mapper.TechItemMapper;
import com.techitems.model.TechItem;
import com.techitems.repository.TechItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TechItemService {
    
    private final TechItemRepository repository;
    private final TechItemMapper mapper;
    
    @Transactional(readOnly = true)
    public List<TechItemResponseDTO> findAll() {
        log.info("Buscando todos os itens de tecnologia");
        return repository.findAll().stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public TechItemResponseDTO findById(Long id) {
        log.info("Buscando item de tecnologia com ID: {}", id);
        TechItem item = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item não encontrado com ID: " + id));
        return mapper.toResponseDTO(item);
    }
    
    @Transactional
    public TechItemResponseDTO create(TechItemRequestDTO requestDTO) {
        log.info("Criando novo item de tecnologia: {}", requestDTO.getName());
        TechItem item = mapper.toEntity(requestDTO);
        TechItem savedItem = repository.save(item);
        log.info("Item criado com sucesso com ID: {}", savedItem.getId());
        return mapper.toResponseDTO(savedItem);
    }
    
    @Transactional
    public TechItemResponseDTO update(Long id, TechItemRequestDTO requestDTO) {
        log.info("Atualizando item de tecnologia com ID: {}", id);
        TechItem item = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item não encontrado com ID: " + id));
        
        mapper.updateEntity(item, requestDTO);
        TechItem updatedItem = repository.save(item);
        log.info("Item atualizado com sucesso: {}", id);
        return mapper.toResponseDTO(updatedItem);
    }
    
    @Transactional
    public void delete(Long id) {
        log.info("Deletando item de tecnologia com ID: {}", id);
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Item não encontrado com ID: " + id);
        }
        repository.deleteById(id);
        log.info("Item deletado com sucesso: {}", id);
    }
    
    @Transactional(readOnly = true)
    public List<TechItemResponseDTO> findByCategory(String category) {
        log.info("Buscando itens por categoria: {}", category);
        return repository.findByCategory(category).stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<TechItemResponseDTO> findByBrand(String brand) {
        log.info("Buscando itens por marca: {}", brand);
        return repository.findByBrand(brand).stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}
