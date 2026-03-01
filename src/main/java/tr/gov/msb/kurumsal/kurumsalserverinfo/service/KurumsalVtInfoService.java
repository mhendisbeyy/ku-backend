package tr.gov.msb.kurumsal.kurumsalserverinfo.service;

import tr.gov.msb.kurumsal.kurumsalserverinfo.dto.KurumsalServerInfoDTO;
import tr.gov.msb.kurumsal.kurumsalserverinfo.dto.KurumsalVtInfoDTO;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfo;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfo;

import java.util.List;

public interface KurumsalVtInfoService {
	List<KurumsalVtInfoDTO> findAllKurumsalVtInfo();
	KurumsalVtInfo updateKurumsalVtInfo(KurumsalVtInfoDTO kurumsalVtInfoDTO);
	List<KurumsalVtInfoDTO> kurumsalVtInfoListByAktif();

	KurumsalVtInfo saveKurumsalVtInfo(KurumsalVtInfoDTO kurumsalVtInfoDTO);

	void deleteKurumsalVtInfo(KurumsalVtInfoDTO kurumsalVtInfoDTO);

}
