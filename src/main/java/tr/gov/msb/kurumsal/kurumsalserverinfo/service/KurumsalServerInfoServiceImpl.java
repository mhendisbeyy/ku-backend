package tr.gov.msb.kurumsal.kurumsalserverinfo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tr.gov.msb.kurumsal.kurumsalserverinfo.converter.KurumsalServerInfoConverter;
import tr.gov.msb.kurumsal.kurumsalserverinfo.dto.KurumsalServerInfoDTO;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfo;
import tr.gov.msb.kurumsal.common.exceptionhandling.ResourceNotFoundException;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.KurumsalServerInfoAgRepository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.KurumsalServerInfoOsRepository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.KurumsalServerInfoRepository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfoAg;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfoOs;
import tr.gov.msb.kurumsal.common.utility.BaseUtils;

import java.util.List;

@Service
public class KurumsalServerInfoServiceImpl implements KurumsalServerInfoService {

	private final KurumsalServerInfoRepository kurumsalServerInfoRepository;

	@Autowired
	KurumsalServerInfoAgRepository kurumsalServerInfoAgRepository;

	@Autowired
	KurumsalServerInfoOsRepository kurumsalServerInfoOsRepository;

	public KurumsalServerInfoServiceImpl(KurumsalServerInfoRepository kurumsalServerInfoRepository) {
		this.kurumsalServerInfoRepository = kurumsalServerInfoRepository;
	}
	@Override
	public List<KurumsalServerInfoDTO> findAllKurumsalServerInfo() {
		List<KurumsalServerInfo> serverInfoList =  kurumsalServerInfoRepository.findAll();
		KurumsalServerInfoConverter converter = new KurumsalServerInfoConverter();
		return converter.kurumsalServerInfoListToKurumsalServerInfoDTOList(serverInfoList);
	}

	@Override
	public KurumsalServerInfo updateKurumsalInfo(KurumsalServerInfoDTO kurumsalServerInfoDTO) {
		if(!BaseUtils.isEmpty(kurumsalServerInfoDTO)){

			KurumsalServerInfoConverter converter = new KurumsalServerInfoConverter();
			KurumsalServerInfo serverInfo = converter.kurumsalServerInfoDTOToKurumsalServerInfo(kurumsalServerInfoDTO);

			KurumsalServerInfo serverInfo2 = kurumsalServerInfoRepository.findById(serverInfo.getId()).orElseThrow(
					() ->  new ResourceNotFoundException("KurumsalServerInfo", "KurumsalServerInfoId", kurumsalServerInfoDTO.getId().toString())
			);

			KurumsalServerInfoAg ag = kurumsalServerInfoAgRepository.findById(kurumsalServerInfoDTO.getAgIdNo().longValue()).orElseThrow(() -> new RuntimeException("Ağ bulunamadı"));
			KurumsalServerInfoOs os = kurumsalServerInfoOsRepository.findById(kurumsalServerInfoDTO.getSunucuOsId().longValue()).orElseThrow(() -> new RuntimeException("Ağ bulunamadı"));
			serverInfo2.setAg(ag);
			serverInfo2.setOs(os);
			serverInfo2.setId(serverInfo.getId());
			serverInfo2.setSunucuAdi(serverInfo.getSunucuAdi());
			serverInfo2.setKullaniciAdi(serverInfo.getKullaniciAdi());
			serverInfo2.setSunucuIp(serverInfo.getSunucuIp());
			serverInfo2.setUygulamaPath(serverInfo.getUygulamaPath());
			serverInfo2.setSifre(serverInfo.getSifre());
			serverInfo2.setAktif(serverInfo.isAktif());
			serverInfo2.setAciklama(serverInfo.getAciklama());
			KurumsalServerInfo info = kurumsalServerInfoRepository.save(serverInfo2);
			return info;
		}
		return null;
	}

	@Override
	public List<KurumsalServerInfoDTO> kurumsalInfoListByAktif() {
		List<KurumsalServerInfo> kurumsalServerInfoList = kurumsalServerInfoRepository.findByAktifTrue();
		KurumsalServerInfoConverter converter = new KurumsalServerInfoConverter();
		return converter.kurumsalServerInfoListToKurumsalServerInfoDTOList(kurumsalServerInfoList);
	}

	@Override
	public KurumsalServerInfo saveKurumsalInfo(KurumsalServerInfoDTO kurumsalServerInfoDTO) {
		if(!BaseUtils.isEmpty(kurumsalServerInfoDTO)){
			KurumsalServerInfoConverter converter = new KurumsalServerInfoConverter();
			KurumsalServerInfo serverInfo = converter.kurumsalServerInfoDTOToKurumsalServerInfo(kurumsalServerInfoDTO);
			KurumsalServerInfoAg ag = kurumsalServerInfoAgRepository.findById(kurumsalServerInfoDTO.getAgIdNo().longValue()).orElseThrow(() -> new RuntimeException("Ağ bulunamadı"));
			KurumsalServerInfoOs os = kurumsalServerInfoOsRepository.findById(kurumsalServerInfoDTO.getSunucuOsId().longValue()).orElseThrow(() -> new RuntimeException("Ağ bulunamadı"));
			serverInfo.setAg(ag);
			serverInfo.setOs(os);
			KurumsalServerInfo savedKurumsalServerInfo = kurumsalServerInfoRepository.save(serverInfo);
			return  savedKurumsalServerInfo;
		}
		return null;
	}

	@Override
	public void deleteKurumsalInfo(KurumsalServerInfoDTO kurumsalServerInfoDTO) {
		if(!BaseUtils.isEmpty(kurumsalServerInfoDTO)){
			kurumsalServerInfoDTO.setAktif(false);
			KurumsalServerInfoConverter converter = new KurumsalServerInfoConverter();
			KurumsalServerInfo info = new KurumsalServerInfo();
			info = converter.kurumsalServerInfoDTOToKurumsalServerInfo(kurumsalServerInfoDTO);
			kurumsalServerInfoRepository.save(info);
		}
	}

}
