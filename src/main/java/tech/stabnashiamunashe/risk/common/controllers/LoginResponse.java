package tech.stabnashiamunashe.risk.common.controllers;

import lombok.Builder;

@Builder
public record LoginResponse(String token, UserResponse user) {
}
