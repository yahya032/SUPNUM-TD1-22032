package mr.supnum.comm_soap_to_rest.service;

import java.util.List;

import org.springframework.ws.client.core.WebServiceMessageCallback;
import org.springframework.ws.client.core.WebServiceTemplate;

import jakarta.xml.soap.SOAPMessage;
import mr.supnum.comm_soap_to_rest.soap.generated.CreateServeurRequest;
import mr.supnum.comm_soap_to_rest.soap.generated.CreateServeurResponse;
import mr.supnum.comm_soap_to_rest.soap.generated.DeleteServeurRequest;
import mr.supnum.comm_soap_to_rest.soap.generated.DeleteServeurResponse;
import mr.supnum.comm_soap_to_rest.soap.generated.GetAllServeursRequest;
import mr.supnum.comm_soap_to_rest.soap.generated.GetAllServeursResponse;
import mr.supnum.comm_soap_to_rest.soap.generated.GetStatusRequest;
import mr.supnum.comm_soap_to_rest.soap.generated.GetStatusResponse;
import mr.supnum.comm_soap_to_rest.soap.generated.RenameServeurRequest;
import mr.supnum.comm_soap_to_rest.soap.generated.RenameServeurResponse;
import mr.supnum.comm_soap_to_rest.soap.generated.Serveur;
import mr.supnum.comm_soap_to_rest.soap.generated.StartServeurRequest;
import mr.supnum.comm_soap_to_rest.soap.generated.StartServeurResponse;
import mr.supnum.comm_soap_to_rest.soap.generated.StopServeurRequest;
import mr.supnum.comm_soap_to_rest.soap.generated.StopServeurResponse;

import org.springframework.stereotype.Service;

@Service
public class ServerConsumerServiceImpl implements ServerConsumerService {
    private final WebServiceTemplate webServiceTemplate;

    public ServerConsumerServiceImpl(WebServiceTemplate webServiceTemplate) {
        this.webServiceTemplate = webServiceTemplate;
    }

    @Override
    public List<Serveur> getAllServers() {
        try {
            GetAllServeursRequest request = new GetAllServeursRequest();
            WebServiceMessageCallback msgCoCallback = msg -> {
                if (msg instanceof SOAPMessage soapMessage) {
                    soapMessage.getMimeHeaders().setHeader("SOAPAction", "");
                }
            };
            GetAllServeursResponse response = (GetAllServeursResponse) webServiceTemplate.marshalSendAndReceive(request,
                    msgCoCallback);
            return response.getServeur();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean getServerStatus(Long id) {
        try {
            GetStatusRequest request = new GetStatusRequest();
            request.setId(id);
            GetStatusResponse response = (GetStatusResponse) webServiceTemplate.marshalSendAndReceive(request,
                    msg -> {
                        if (msg instanceof org.springframework.ws.soap.saaj.SaajSoapMessage saajSoapMessage) {
                            saajSoapMessage.getSaajMessage().getMimeHeaders().setHeader("SOAPAction", "");
                        }
                    });
            return response.isStatus();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Serveur createServer(Serveur serveur) {
        try {
            CreateServeurRequest request = new CreateServeurRequest();
            request.setName(serveur.getName());
            request.setIpAddress(serveur.getIpAddress());
            CreateServeurResponse response = (CreateServeurResponse) webServiceTemplate.marshalSendAndReceive(request,
                    msg -> {
                        if (msg instanceof org.springframework.ws.soap.saaj.SaajSoapMessage saajSoapMessage) {
                            saajSoapMessage.getSaajMessage().getMimeHeaders().setHeader("SOAPAction", "");
                        }
                    });
            return response.getServeur();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean renameServer(Long id, String newName) {
        try {
            RenameServeurRequest request = new RenameServeurRequest();
            request.setId(id);
            request.setNewName(newName);
            RenameServeurResponse response = (RenameServeurResponse) webServiceTemplate.marshalSendAndReceive(request,
                    msg -> {
                        if (msg instanceof org.springframework.ws.soap.saaj.SaajSoapMessage saajSoapMessage) {
                            saajSoapMessage.getSaajMessage().getMimeHeaders().setHeader("SOAPAction", "");
                        }
                    });
            return response.isSuccess();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean startServer(Long id) {
        try {
            StartServeurRequest request = new StartServeurRequest();
            request.setId(id);
            StartServeurResponse response = (StartServeurResponse) webServiceTemplate.marshalSendAndReceive(request,
                    msg -> {
                        if (msg instanceof org.springframework.ws.soap.saaj.SaajSoapMessage saajSoapMessage) {
                            saajSoapMessage.getSaajMessage().getMimeHeaders().setHeader("SOAPAction", "");
                        }
                    });
            return response.isSuccess();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean stopServer(Long id) {
        try {
            StopServeurRequest request = new StopServeurRequest();
            request.setId(id);
            StopServeurResponse response = (StopServeurResponse) webServiceTemplate.marshalSendAndReceive(request,
                    msg -> {
                        if (msg instanceof org.springframework.ws.soap.saaj.SaajSoapMessage saajSoapMessage) {
                            saajSoapMessage.getSaajMessage().getMimeHeaders().setHeader("SOAPAction", "");
                        }
                    });
            return response.isSuccess();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteServer(Long id) {
        try {
            DeleteServeurRequest request = new DeleteServeurRequest();
            request.setId(id);
            DeleteServeurResponse response = (DeleteServeurResponse) webServiceTemplate.marshalSendAndReceive(request,
                    msg -> {
                        if (msg instanceof org.springframework.ws.soap.saaj.SaajSoapMessage saajSoapMessage) {
                            saajSoapMessage.getSaajMessage().getMimeHeaders().setHeader("SOAPAction", "");
                        }
                    });
            return response.isSuccess();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
