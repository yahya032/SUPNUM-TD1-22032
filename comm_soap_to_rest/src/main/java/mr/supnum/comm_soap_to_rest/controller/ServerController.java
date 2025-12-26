package mr.supnum.comm_soap_to_rest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mr.supnum.comm_soap_to_rest.service.ServerConsumerService;
import mr.supnum.comm_soap_to_rest.soap.generated.Serveur;

@RestController
@RequestMapping("/servers")
public class ServerController {
    private final ServerConsumerService serverConsumerService;

    public ServerController(ServerConsumerService serverConsumerService) {
        this.serverConsumerService = serverConsumerService;
    }

    @GetMapping
    public List<Serveur> getAllServers() {
        return serverConsumerService.getAllServers();
    }

    @GetMapping("/{id}/status")
    public boolean getServerStatus(@PathVariable Long id) {
        return serverConsumerService.getServerStatus(id);
    }

    @PostMapping
    public Serveur createServer(@RequestBody Serveur serveur) {
        return serverConsumerService.createServer(serveur);
    }

    @PutMapping("/{id}/rename")
    public boolean renameServer(@PathVariable Long id, @RequestParam String newName) {
        return serverConsumerService.renameServer(id, newName);
    }

    @PostMapping("/{id}/start")
    public boolean startServer(@PathVariable Long id) {
        return serverConsumerService.startServer(id);
    }

    @PostMapping("/{id}/stop")
    public boolean stopServer(@PathVariable Long id) {
        return serverConsumerService.stopServer(id);
    }

    @DeleteMapping("/{id}")
    public boolean deleteServer(@PathVariable Long id) {
        return serverConsumerService.deleteServer(id);
    }

}
