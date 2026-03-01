package tr.gov.msb.kurumsal.kurumsalserverinfo.service;

import org.springframework.stereotype.Service;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfoOrtam;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.KurumsalVtInfoOrtamRepository;

import java.util.List;

@Service
public class KurumsalVtInfoOrtamServiceImpl implements KurumsalVtInfoOrtamService {

	private final KurumsalVtInfoOrtamRepository kurumsalVtInfoOrtamRepository;

	public KurumsalVtInfoOrtamServiceImpl(KurumsalVtInfoOrtamRepository kurumsalVtInfoOrtamRepository) {
		this.kurumsalVtInfoOrtamRepository = kurumsalVtInfoOrtamRepository;
	}

	@Override
	public List<KurumsalVtInfoOrtam> findAllKurumsalVtInfoOrtam() {
		return kurumsalVtInfoOrtamRepository.findAll();
	}
}
