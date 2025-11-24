package com.codewithmosh.store.mappers;

import com.codewithmosh.store.dtos.CartItemDto;
import com.codewithmosh.store.entities.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CartItemMapper {
    @Mapping(target = "totalPrice", expression = "java(cartItem.getTotalPrice())")
    CartItemDto toCartItemDto(CartItem cartItem);

    CartItem toCartItem(CartItemDto cartItemDto);

    @Mapping(target = "id", ignore = true)
    void update(CartItemDto cartItemDto, @MappingTarget CartItem cartItem);
}
