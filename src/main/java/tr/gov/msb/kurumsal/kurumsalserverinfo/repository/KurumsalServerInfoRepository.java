package tr.gov.msb.kurumsal.kurumsalserverinfo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfo;

import java.util.List;

@Repository
public interface KurumsalServerInfoRepository extends JpaRepository<KurumsalServerInfo, Long> {
    List<KurumsalServerInfo> findByAktifTrue();
}
