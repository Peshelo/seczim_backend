package tech.stabnashiamunashe.risk.common.controllers;

import lombok.Builder;
import java.util.List;

@Builder
public record UserResponse(int id, String username, List<String> roles, String email) {}

