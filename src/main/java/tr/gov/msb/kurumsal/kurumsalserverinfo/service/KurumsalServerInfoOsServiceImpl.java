package tr.gov.msb.kurumsal.kurumsalserverinfo.service;

import org.springframework.stereotype.Service;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfoOs;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.KurumsalServerInfoOsRepository;

import java.util.List;

@Service
public class KurumsalServerInfoOsServiceImpl implements KurumsalServerInfoOsService {

	private final KurumsalServerInfoOsRepository kurumsalServerInfoOsRepository;

	public KurumsalServerInfoOsServiceImpl(KurumsalServerInfoOsRepository kurumsalServerInfoOsRepository) {
		this.kurumsalServerInfoOsRepository = kurumsalServerInfoOsRepository;
	}

	@Override
	public List<KurumsalServerInfoOs> findAllKurumsalServerInfoOs() {
		return kurumsalServerInfoOsRepository.findAll();
	}
}
