package tr.gov.msb.kurumsal.kurumsalserverinfo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tr.gov.msb.kurumsal.kurumsalserverinfo.dto.KurumsalServerInfoDTO;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfo;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.KurumsalServerInfoAgRepository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.KurumsalServerInfoOsRepository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.KurumsalServerInfoRepository;
import tr.gov.msb.kurumsal.kurumsalserverinfo.service.KurumsalServerInfoAgServiceImpl;
import tr.gov.msb.kurumsal.kurumsalserverinfo.service.KurumsalServerInfoOsServiceImpl;
import tr.gov.msb.kurumsal.kurumsalserverinfo.service.KurumsalServerInfoServiceImpl;


@RestController
@RequestMapping("/server")
@RequiredArgsConstructor
public class KurumsalServerInfoController {

    @Autowired
    private KurumsalServerInfoAgServiceImpl kurumsalServerInfoAgServiceImpl;
    @Autowired
    private KurumsalServerInfoOsServiceImpl kurumsalServerInfoOsServiceImpl;
    @Autowired
    private KurumsalServerInfoServiceImpl kurumsalServerInfoServiceImpl;
    @Autowired
    private KurumsalServerInfoRepository kurumsalServerInfoRepository;

    @Autowired
    private KurumsalServerInfoOsRepository kurumsalServerInfoOsRepository;

    @Autowired
    private KurumsalServerInfoAgRepository kurumsalServerInfoAgRepository;

    @GetMapping("/agList")
    public ResponseEntity<?> getAgList() {
        return new ResponseEntity<>(kurumsalServerInfoAgServiceImpl.findAllKurumsalServerInfoAgs(),HttpStatus.OK);
    }

    @GetMapping("/osList")
    public ResponseEntity<?> getOsList() {
        return new ResponseEntity<>(kurumsalServerInfoOsServiceImpl.findAllKurumsalServerInfoOs(),HttpStatus.OK);
    }

    @GetMapping("/serverList")
    public ResponseEntity<?> getServerList() {
        return new ResponseEntity<>(kurumsalServerInfoServiceImpl.findAllKurumsalServerInfo(),HttpStatus.OK);
    }

    @GetMapping("/serverListByAktif")
    public ResponseEntity<?> getServerListByAktif() {
        return new ResponseEntity<>(kurumsalServerInfoServiceImpl.kurumsalInfoListByAktif(),HttpStatus.OK);
    }

    @PostMapping("/server")
    public KurumsalServerInfo saveServer(@RequestBody KurumsalServerInfoDTO serverDTO) {
        return kurumsalServerInfoServiceImpl.saveKurumsalInfo(serverDTO);
    }

    @PutMapping("/server")
    public KurumsalServerInfo updateServer(@RequestBody KurumsalServerInfoDTO serverDTO) {
      return kurumsalServerInfoServiceImpl.updateKurumsalInfo(serverDTO);
    }

    @PutMapping("/deleteServer")
    public void deleteServer(@RequestBody KurumsalServerInfoDTO serverInfoDTO){
        kurumsalServerInfoServiceImpl.deleteKurumsalInfo(serverInfoDTO);
    }

}
