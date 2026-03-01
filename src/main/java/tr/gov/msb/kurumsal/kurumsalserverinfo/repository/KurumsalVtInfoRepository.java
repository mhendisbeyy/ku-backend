package tr.gov.msb.kurumsal.kurumsalserverinfo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfo;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfoTip;

import java.util.List;

@Repository
public interface KurumsalVtInfoRepository extends JpaRepository<KurumsalVtInfo, Long> {
    List<KurumsalVtInfo> findByAktifTrue();
}
