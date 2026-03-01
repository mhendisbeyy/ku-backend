package tr.gov.msb.kurumsal.kurumsalserverinfo.service;

import org.springframework.stereotype.Service;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.KurumsalServerInfoAgRepository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfoAg;

import java.util.List;

@Service
public class KurumsalServerInfoAgServiceImpl implements KurumsalServerInfoAgService {

	private final KurumsalServerInfoAgRepository kurumsalServerInfoAgRepository;

	public KurumsalServerInfoAgServiceImpl(KurumsalServerInfoAgRepository kurumsalServerInfoAgRepository) {
		this.kurumsalServerInfoAgRepository = kurumsalServerInfoAgRepository;
	}

	@Override
	public List<KurumsalServerInfoAg> findAllKurumsalServerInfoAgs() {
		return kurumsalServerInfoAgRepository.findAll();
	}
}
