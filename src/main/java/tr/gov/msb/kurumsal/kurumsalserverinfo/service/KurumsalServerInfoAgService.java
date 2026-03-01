package tr.gov.msb.kurumsal.kurumsalserverinfo.service;

import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfoAg;

import java.util.List;

public interface KurumsalServerInfoAgService {
	List<KurumsalServerInfoAg> findAllKurumsalServerInfoAgs();

}
