package tr.gov.msb.kurumsal.kurumsalserverinfo.service;

import tr.gov.msb.kurumsal.kurumsalserverinfo.dto.KurumsalServerInfoDTO;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfo;

import java.util.List;

public interface KurumsalServerInfoService {
	List<KurumsalServerInfoDTO> findAllKurumsalServerInfo();
	KurumsalServerInfo updateKurumsalInfo(KurumsalServerInfoDTO kurumsalServerInfoDTO);
	List<KurumsalServerInfoDTO> kurumsalInfoListByAktif();

	KurumsalServerInfo saveKurumsalInfo(KurumsalServerInfoDTO kurumsalServerInfoDTO);

	void deleteKurumsalInfo(KurumsalServerInfoDTO kurumsalServerInfoDTO);

}
