package tn.esprit.tp1.services;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tn.esprit.tp1.entity.Chambre;
import tn.esprit.tp1.entity.Etudiant;
import tn.esprit.tp1.entity.TypeChambre;
import tn.esprit.tp1.Repository.ChambreRepository;
import tn.esprit.tp1.Repository.EtudiantRepository;
import tn.esprit.tp1.Repository.UniversiteRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@AllArgsConstructor
public class ChambreServiceImpl implements IChambreService {
    ChambreRepository chambreRepository;
    EtudiantRepository etudiantRepository;
    UniversiteRepository universiteRepository;
    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre retrieveChambre(Long chambreId) {
        return chambreRepository.findById(chambreId).orElse(null);
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public void removeChambre(Long chambreId) {
        chambreRepository.deleteById(chambreId);
    }

    @Override
    public Chambre modifyChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre trouverchambreSelonEtudiant(long Cin) {
        Etudiant etudiant = etudiantRepository.findByCinEtudiant(Cin);
        if (etudiant != null && !etudiant.getReservations().isEmpty()) {
            return etudiant.getReservations().iterator().next().getChambre();
        }
        return null;
    }

    @Override
    public List<Chambre> recupererChambresSelonTyp(TypeChambre tc) {
        return chambreRepository.findAllByTypeC(tc);
    }
}
