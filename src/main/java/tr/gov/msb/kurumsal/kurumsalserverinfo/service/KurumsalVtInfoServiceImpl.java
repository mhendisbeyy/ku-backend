package tr.gov.msb.kurumsal.kurumsalserverinfo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tr.gov.msb.kurumsal.common.exceptionhandling.ResourceNotFoundException;
import tr.gov.msb.kurumsal.common.utility.BaseUtils;
import tr.gov.msb.kurumsal.kurumsalserverinfo.converter.KurumsalVtInfoConverter;
import tr.gov.msb.kurumsal.kurumsalserverinfo.dto.KurumsalVtInfoDTO;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.*;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.*;

import java.util.List;

@Service
public class KurumsalVtInfoServiceImpl implements KurumsalVtInfoService {

	private final KurumsalVtInfoRepository kurumsalVtInfoRepository;

	@Autowired
	KurumsalServerInfoAgRepository kurumsalServerInfoAgRepository;

	@Autowired
	KurumsalVtInfoTipRepository kurumsalVtInfoTipRepository;

	@Autowired
	KurumsalVtInfoOrtamRepository kurumsalVtInfoOrtamRepository;

	public KurumsalVtInfoServiceImpl(KurumsalVtInfoRepository kurumsalVtInfoRepository) {
		this.kurumsalVtInfoRepository = kurumsalVtInfoRepository;
	}

	@Override
	public List<KurumsalVtInfoDTO> findAllKurumsalVtInfo() {
		List<KurumsalVtInfo> serverInfoList =  kurumsalVtInfoRepository.findAll();
		KurumsalVtInfoConverter converter = new KurumsalVtInfoConverter();
		return converter.kurumsalVtInfoListToKurumsalVtInfoDTOList(serverInfoList);
	}

	@Override
	public KurumsalVtInfo updateKurumsalVtInfo(KurumsalVtInfoDTO kurumsalVtInfoDTO) {
		if(!BaseUtils.isEmpty(kurumsalVtInfoDTO)){

			KurumsalVtInfoConverter converter = new KurumsalVtInfoConverter();
			KurumsalVtInfo serverInfo = converter.kurumsalVtInfoDTOToKurumsalVtInfo(kurumsalVtInfoDTO);

			KurumsalVtInfo serverInfo2 = kurumsalVtInfoRepository.findById(serverInfo.getId()).orElseThrow(
					() ->  new ResourceNotFoundException("KurumsalVtInfo", "KurumsalVtInfoId", kurumsalVtInfoDTO.getId().toString())
			);

			KurumsalServerInfoAg ag = kurumsalServerInfoAgRepository.findById(kurumsalVtInfoDTO.getAgIdNo().longValue()).orElseThrow(() -> new RuntimeException("Ağ bulunamadı"));
			KurumsalVtInfoTip tip = kurumsalVtInfoTipRepository.findById(kurumsalVtInfoDTO.getTipId().longValue()).orElseThrow(() -> new RuntimeException("Tip bulunamadı"));
			KurumsalVtInfoOrtam ortam = kurumsalVtInfoOrtamRepository.findById(kurumsalVtInfoDTO.getOrtamId().longValue()).orElseThrow(() -> new RuntimeException("Ortam bulunamadı"));
			serverInfo2.setAg(ag);
			serverInfo2.setTip(tip);
			serverInfo2.setOrtam(ortam);
			serverInfo2.setId(serverInfo.getId());
			serverInfo2.setServiceAdi(serverInfo.getServiceAdi());
			serverInfo2.setKullaniciAdi(serverInfo.getKullaniciAdi());
			serverInfo2.setUygulamaAdi(serverInfo.getUygulamaAdi());
			serverInfo2.setSifre(serverInfo.getSifre());
			serverInfo2.setAktif(serverInfo.isAktif());
			serverInfo2.setAciklama(serverInfo.getAciklama());
			KurumsalVtInfo info = kurumsalVtInfoRepository.save(serverInfo2);
			return info;
		}
		return null;
	}

	@Override
	public List<KurumsalVtInfoDTO> kurumsalVtInfoListByAktif() {
		List<KurumsalVtInfo> kurumsalServerInfoList = kurumsalVtInfoRepository.findByAktifTrue();
		KurumsalVtInfoConverter converter = new KurumsalVtInfoConverter();
		return converter.kurumsalVtInfoListToKurumsalVtInfoDTOList(kurumsalServerInfoList);
	}

	@Override
	public KurumsalVtInfo saveKurumsalVtInfo(KurumsalVtInfoDTO kurumsalVtInfoDTO) {
		if(!BaseUtils.isEmpty(kurumsalVtInfoDTO)){
			KurumsalVtInfoConverter converter = new KurumsalVtInfoConverter();
			KurumsalVtInfo serverInfo = converter.kurumsalVtInfoDTOToKurumsalVtInfo(kurumsalVtInfoDTO);
			KurumsalServerInfoAg ag = kurumsalServerInfoAgRepository.findById(kurumsalVtInfoDTO.getAgIdNo().longValue()).orElseThrow(() -> new RuntimeException("Ağ bulunamadı"));
			KurumsalVtInfoTip tip = kurumsalVtInfoTipRepository.findById(kurumsalVtInfoDTO.getTipId().longValue()).orElseThrow(() -> new RuntimeException("Tip bulunamadı"));
			KurumsalVtInfoOrtam ortam = kurumsalVtInfoOrtamRepository.findById(kurumsalVtInfoDTO.getOrtamId().longValue()).orElseThrow(() -> new RuntimeException("Ortam bulunamadı"));

			serverInfo.setAg(ag);
			serverInfo.setTip(tip);
			serverInfo.setOrtam(ortam);
			KurumsalVtInfo savedKurumsalServerInfo = kurumsalVtInfoRepository.save(serverInfo);
			return  savedKurumsalServerInfo;
		}
		return null;
	}

	@Override
	public void deleteKurumsalVtInfo(KurumsalVtInfoDTO kurumsalVtInfoDTO) {
		if(!BaseUtils.isEmpty(kurumsalVtInfoDTO)){
			kurumsalVtInfoDTO.setAktif(false);
			KurumsalVtInfoConverter converter = new KurumsalVtInfoConverter();
			KurumsalVtInfo info = new KurumsalVtInfo();
			info = converter.kurumsalVtInfoDTOToKurumsalVtInfo(kurumsalVtInfoDTO);
			kurumsalVtInfoRepository.save(info);
		}
	}
}
