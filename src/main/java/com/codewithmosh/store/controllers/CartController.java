package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dtos.AddToCartDto;
import com.codewithmosh.store.dtos.CartDto;
import com.codewithmosh.store.dtos.CartItemDto;
import com.codewithmosh.store.dtos.UpdateQuantityDto;
import com.codewithmosh.store.exceptions.CartItemNotFoundException;
import com.codewithmosh.store.exceptions.CartNotFoundException;
import com.codewithmosh.store.exceptions.ProductNotFoundException;
import com.codewithmosh.store.services.CartService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("carts")
public class CartController {
    private final CartService cartService;

    @PostMapping
    public ResponseEntity<CartDto> create(
            UriComponentsBuilder uriBuilder
    ) {
        var cartDto = cartService.createCart();

        var uri = uriBuilder.path("/carts/{id}").buildAndExpand(cartDto.getId()).toUri();
        return ResponseEntity.created(uri).body(cartDto);
    }

    @PostMapping("/{cartId}/items")
    public ResponseEntity<CartItemDto> addToCart(
            @PathVariable String cartId,
            @Valid @RequestBody AddToCartDto addToCartDto
    ) {
        var cartItemDto = cartService.addItemToCart(cartId, addToCartDto.getProductId());

        return ResponseEntity.ok().body(cartItemDto);
    }

    @GetMapping("/{cartId}")
    public ResponseEntity<CartDto> getCart(@PathVariable String cartId) {
        var cartdto = cartService.getCart(cartId);

        return ResponseEntity.ok().body(cartdto);
    }

    @PutMapping("/{cartId}/items/{productId}")
    public ResponseEntity<CartItemDto> updateItem(
            @PathVariable String cartId,
            @PathVariable Long productId,
            @Valid @RequestBody UpdateQuantityDto updateQuantityDto
            ) {
        var cartItemDto = cartService.updateCartItem(
                cartId,
                productId,
                updateQuantityDto.getQuantity()
        );

        return ResponseEntity.ok().body(cartItemDto);
    }

    @DeleteMapping("/{cartId}/items/{productId}")
    public ResponseEntity<Void> removeProduct(
            @PathVariable String cartId,
            @PathVariable Long productId
    ) {
        cartService.removeItemFromCart(cartId, productId);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{cartId}/items")
    public ResponseEntity<Void> clearCart(
            @PathVariable String cartId
    ) {
        cartService.clearCart(cartId);

        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(CartNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleCartNotFoundException() {
        return ResponseEntity.status(404).body(
                Map.of("error", "Cart was not found.")
        );
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleProductNotFoundException() {
        return ResponseEntity.status(400).body(
                Map.of("error", "Product was not found in cart.")
        );
    }

    @ExceptionHandler(CartItemNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleCartItemNotFoundException() {
        return ResponseEntity.status(400).body(
                Map.of("error", "Cart Item was not found.")
        );
    }
}
