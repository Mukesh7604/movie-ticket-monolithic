package com.htc.movieticketbooking.util;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DtoConverter {
//
    @Autowired
    private ModelMapper modelMapper;

    public <E, D> D convertToDTO(E entity, Class<D> dtoClass) {
        return modelMapper.map(entity, dtoClass);
    }
   
    public <D, E> E convertToEntity(D dtoClass, Class<E> entity) {
        return modelMapper.map(dtoClass,entity);
    }

    public <E, D> List<D> convertToDTOList(List<E> entityList, Class<D> dtoClass) {
        return entityList.stream()
                .map(entity -> modelMapper.map(entity, dtoClass))
                .collect(Collectors.toList());
    }
}