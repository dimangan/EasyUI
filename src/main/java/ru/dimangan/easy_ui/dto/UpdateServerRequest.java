package ru.dimangan.easy_ui.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.IpAddress;

/**
 * Изменяемые параметры сервера; пустой или отсутствующий пароль сохраняет текущий.
 *
 * @param host IP-адрес сервера
 * @param domain доменное имя сервера
 * @param username имя пользователя SSH и панели 3x-ui
 * @param password новый пароль или пустое значение для сохранения текущего
 * @param enabled участие сервера в операциях с пользователями
 */
public record UpdateServerRequest(
        @NotBlank @IpAddress String host,
        @NotBlank String domain,
        @NotBlank String username,
        String password,
        @NotNull Boolean enabled
) {
}
