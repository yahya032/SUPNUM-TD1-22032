package sys.monotoring.monotoring_system.soap;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import sys.monotoring.monotoring_system.model.Serveur;
import sys.monotoring.monotoring_system.service.ServeurService;
import sys.monotoring.monotoring_system.soap.dto.CreateServeurRequest;
import sys.monotoring.monotoring_system.soap.dto.CreateServeurResponse;
import sys.monotoring.monotoring_system.soap.dto.DeleteServeurRequest;
import sys.monotoring.monotoring_system.soap.dto.DeleteServeurResponse;
import sys.monotoring.monotoring_system.soap.dto.GetAllServeursResponse;
import sys.monotoring.monotoring_system.soap.dto.GetStatusRequest;
import sys.monotoring.monotoring_system.soap.dto.GetStatusResponse;
import sys.monotoring.monotoring_system.soap.dto.RenameServeurRequest;
import sys.monotoring.monotoring_system.soap.dto.RenameServeurResponse;
import sys.monotoring.monotoring_system.soap.dto.StartServeurRequest;
import sys.monotoring.monotoring_system.soap.dto.StartServeurResponse;
import sys.monotoring.monotoring_system.soap.dto.StopServeurRequest;
import sys.monotoring.monotoring_system.soap.dto.StopServeurResponse;

@Endpoint
public class ServeurEndpoint {

    private static final String NAMESPACE_URI = "http://monotoring.sys/soap";

    @Autowired
    private ServeurService serveurService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateServeurRequest")
    @ResponsePayload
    public CreateServeurResponse createServeur(@RequestPayload CreateServeurRequest request) {
        Serveur created = serveurService.createServeur(request.getName(), request.getIpAddress());

        CreateServeurResponse response = new CreateServeurResponse();
        response.setServeur(mapToSoapServeur(created));
        return response;
    }

    // ===================== GET ALL =====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetAllServeursRequest")
    @ResponsePayload
    public GetAllServeursResponse getAllServeurs() {
        List<Serveur> serveurs = serveurService.getAllServeurs();

        GetAllServeursResponse response = new GetAllServeursResponse();
        serveurs.forEach(s -> response.getServeur().add(mapToSoapServeur(s)));
        return response;
    }

    // ===================== RENAME =====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "RenameServeurRequest")
    @ResponsePayload
    public RenameServeurResponse renameServeur(@RequestPayload RenameServeurRequest request) {
        boolean success = serveurService.renameServeur(request.getId(), request.getNewName());

        RenameServeurResponse response = new RenameServeurResponse();
        response.setSuccess(success);
        return response;
    }

    // ===================== GET STATUS =====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetStatusRequest")
    @ResponsePayload
    public GetStatusResponse getStatus(@RequestPayload GetStatusRequest request) {
        boolean status = serveurService.getStatus(request.getId());

        GetStatusResponse response = new GetStatusResponse();
        response.setStatus(status);
        return response;
    }

    // ===================== START =====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "StartServeurRequest")
    @ResponsePayload
    public StartServeurResponse startServeur(@RequestPayload StartServeurRequest request) {
        boolean success = serveurService.startServeur(request.getId());

        StartServeurResponse response = new StartServeurResponse();
        response.setSuccess(success);
        return response;
    }

    // ===================== STOP =====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "StopServeurRequest")
    @ResponsePayload
    public StopServeurResponse stopServeur(@RequestPayload StopServeurRequest request) {
        boolean success = serveurService.stopServeur(request.getId());

        StopServeurResponse response = new StopServeurResponse();
        response.setSuccess(success);
        return response;
    }

    // ===================== DELETE =====================
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DeleteServeurRequest")
    @ResponsePayload
    public DeleteServeurResponse deleteServeur(@RequestPayload DeleteServeurRequest request) {
        String error = serveurService.deleteServeur(request.getId());

        DeleteServeurResponse response = new DeleteServeurResponse();
        response.setSuccess(error == null);
        if (error != null) {
            response.setMessage(error);
        }
        return response;
    }

    // ===================== UTILITAIRE =====================
    private sys.monotoring.monotoring_system.soap.dto.Serveur mapToSoapServeur(Serveur entity) {
        sys.monotoring.monotoring_system.soap.dto.Serveur soapServeur = new sys.monotoring.monotoring_system.soap.dto.Serveur();
        soapServeur.setId(entity.getId());
        soapServeur.setName(entity.getName());
        soapServeur.setIpAddress(entity.getIpAddress());
        soapServeur.setStatus(entity.isStatus());
        return soapServeur;
    }
}