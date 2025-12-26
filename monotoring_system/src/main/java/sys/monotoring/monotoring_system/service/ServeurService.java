package sys.monotoring.monotoring_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sys.monotoring.monotoring_system.model.Serveur;
import sys.monotoring.monotoring_system.repository.ServeurRepository;

@Service
public class ServeurService {

    @Autowired
    private ServeurRepository serveurRepository;

    public Serveur createServeur(String name, String ip) {
        Serveur s = new Serveur();
        s.setName(name);
        s.setIpAddress(ip);
        s.setStatus(false);
        return serveurRepository.save(s);
    }

    public List<Serveur> getAllServeurs() {
        return serveurRepository.findAll();
    }

    public boolean renameServeur(Long id, String newName) {
        return serveurRepository.findById(id).map(s -> {
            s.setName(newName);
            serveurRepository.save(s);
            return true;
        }).orElse(false);
    }

    public boolean getStatus(Long id) {
        return serveurRepository.findById(id).map(Serveur::isStatus).orElse(false);
    }

    public boolean startServeur(Long id) {
        return serveurRepository.findById(id).map(s -> {
            s.setStatus(true);
            serveurRepository.save(s);
            return true;
        }).orElse(false);
    }

    public boolean stopServeur(Long id) {
        return serveurRepository.findById(id).map(s -> {
            s.setStatus(false);
            serveurRepository.save(s);
            return true;
        }).orElse(false);
    }

    public String deleteServeur(Long id) {
        if (!serveurRepository.existsById(id)) {
            return "Serveur non trouvé";
        }

        Serveur serveur = serveurRepository.findById(id).get();

        if (serveur.isStatus()) {
            return "Impossible de supprimer un serveur en cours d'exécution";
        }

        serveurRepository.delete(serveur);
        return null; // null signifie succès
    }
}