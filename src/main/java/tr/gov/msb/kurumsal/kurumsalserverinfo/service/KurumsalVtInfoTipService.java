package tr.gov.msb.kurumsal.kurumsalserverinfo.service;

import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfoOs;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfoTip;

import java.util.List;

public interface KurumsalVtInfoTipService {
	List<KurumsalVtInfoTip> findAllKurumsalVtInfoTip();

}
