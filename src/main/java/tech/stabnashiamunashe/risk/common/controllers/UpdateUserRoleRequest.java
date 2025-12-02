package tech.stabnashiamunashe.risk.common.controllers;

import tech.stabnashiamunashe.risk.user_management.enums.UserRole;

public record UpdateUserRoleRequest(String email, UserRole role) {
}