package ru.dimangan.easy_ui.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.dimangan.easy_ui.dto.ServerDTO;
import ru.dimangan.easy_ui.dto.UpdateServerRequest;
import ru.dimangan.easy_ui.services.server.ServerService;
import ru.dimangan.easy_ui.services.server.ServerSetupService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/server")
public class ServerController {
    private final ServerService serverService;
    private final ServerSetupService serverSetupService;

    @PostMapping("/create")
    public ServerDTO create(@RequestBody ServerDTO serverDTO){
        return serverService.createServer(serverDTO);
    }

    /**
     * Обновляет параметры подключения и флаг включения сервера.
     *
     * @param serverId идентификатор сервера
     * @param request новые параметры сервера
     * @return сохранённые данные сервера
     */
    @PutMapping("/update/{serverId}")
    public ServerDTO update(@PathVariable Long serverId, @Valid @RequestBody UpdateServerRequest request) {
        return serverService.updateServer(serverId, request);
    }

    @DeleteMapping("/delete/{serverId}")
    public void delete(@PathVariable Long serverId){
        serverService.deleteServer(serverId);
    }

    @GetMapping("/list")
    public List<ServerDTO> list(){
        return serverService.list();
    }

    @GetMapping("/setup/{serverId}")
    public void setup(@PathVariable Long serverId){
        serverSetupService.setupServer(serverId);
    }
}
