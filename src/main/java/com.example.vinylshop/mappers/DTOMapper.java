package com.example.vinylshop.mappers;

import com.example.vinylshop.entities.BaseEntity;

import java.util.List;

public interface DTOMapper<RESPONSE, REQUEST, T extends BaseEntity> {

    RESPONSE mapToDto(T model);

    List<RESPONSE> mapToDto(List<T> models);

    T mapToEntity(REQUEST dto);
}