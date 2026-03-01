package tr.gov.msb.kurumsal.kurumsalserverinfo.service;

import org.springframework.stereotype.Service;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfoTip;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.KurumsalVtInfoTipRepository;

import java.util.List;

@Service
public class KurumsalVtInfoTipServiceImpl implements KurumsalVtInfoTipService {

	private final KurumsalVtInfoTipRepository kurumsalVtInfoTipRepository;

	public KurumsalVtInfoTipServiceImpl(KurumsalVtInfoTipRepository kurumsalVtInfoTipRepository) {
		this.kurumsalVtInfoTipRepository = kurumsalVtInfoTipRepository;
	}

	@Override
	public List<KurumsalVtInfoTip> findAllKurumsalVtInfoTip() {
		return kurumsalVtInfoTipRepository.findAll();
	}
}
