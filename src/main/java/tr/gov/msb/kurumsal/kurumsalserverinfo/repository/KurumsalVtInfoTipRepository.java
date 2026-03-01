package tr.gov.msb.kurumsal.kurumsalserverinfo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfoAg;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfoTip;

@Repository
public interface KurumsalVtInfoTipRepository extends JpaRepository<KurumsalVtInfoTip, Long> {

}
