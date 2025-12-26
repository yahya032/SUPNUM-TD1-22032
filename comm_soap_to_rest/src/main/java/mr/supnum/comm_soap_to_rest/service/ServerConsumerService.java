package mr.supnum.comm_soap_to_rest.service;

import java.util.List;

import mr.supnum.comm_soap_to_rest.soap.generated.Serveur;

public interface ServerConsumerService {
    List<Serveur> getAllServers();

    boolean getServerStatus(Long id);

    Serveur createServer(Serveur serveur);

    boolean renameServer(Long id, String newName);

    boolean startServer(Long id);

    boolean stopServer(Long id);

    boolean deleteServer(Long id);
}
