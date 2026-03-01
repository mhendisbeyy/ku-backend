package tr.gov.msb.kurumsal.kurumsalserverinfo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfoOrtam;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfoTip;

@Repository
public interface KurumsalVtInfoOrtamRepository extends JpaRepository<KurumsalVtInfoOrtam, Long> {

}
