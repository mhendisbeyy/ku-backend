package tr.gov.msb.kurumsal.kurumsalserverinfo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tr.gov.msb.kurumsal.kurumsalserverinfo.dto.KurumsalVtInfoDTO;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfo;
import tr.gov.msb.kurumsal.kurumsalserverinfo.repository.*;
import tr.gov.msb.kurumsal.kurumsalserverinfo.service.*;


@RestController
@RequestMapping("/vt")
@RequiredArgsConstructor
public class KurumsalVtInfoController {

    @Autowired
    private KurumsalServerInfoAgServiceImpl kurumsalServerInfoAgServiceImpl;
    @Autowired
    private KurumsalVtInfoTipServiceImpl kurumsalVtInfoTipServiceImpl;
    @Autowired
    private KurumsalVtInfoOrtamServiceImpl kurumsalVtInfoOrtamServiceImpl;
    @Autowired
    private KurumsalVtInfoServiceImpl kurumsalVtInfoServiceImpl;


    @GetMapping("/agList")
    public ResponseEntity<?> getAgList() {
        return new ResponseEntity<>(kurumsalServerInfoAgServiceImpl.findAllKurumsalServerInfoAgs(),HttpStatus.OK);
    }

    @GetMapping("/tipList")
    public ResponseEntity<?> getTipList() {
        return new ResponseEntity<>(kurumsalVtInfoTipServiceImpl.findAllKurumsalVtInfoTip(),HttpStatus.OK);
    }

    @GetMapping("/ortamList")
    public ResponseEntity<?> getOrtamList() {
        return new ResponseEntity<>(kurumsalVtInfoOrtamServiceImpl.findAllKurumsalVtInfoOrtam(),HttpStatus.OK);
    }

    @GetMapping("/vtList")
    public ResponseEntity<?> getVtList() {
        return new ResponseEntity<>(kurumsalVtInfoServiceImpl.findAllKurumsalVtInfo(),HttpStatus.OK);
    }

    @GetMapping("/vtListByAktif")
    public ResponseEntity<?> getVtListByAktif() {
        return new ResponseEntity<>(kurumsalVtInfoServiceImpl.kurumsalVtInfoListByAktif(),HttpStatus.OK);
    }

    @PostMapping("/vt")
    public KurumsalVtInfo saveVt(@RequestBody KurumsalVtInfoDTO vtDTO) {
        return kurumsalVtInfoServiceImpl.saveKurumsalVtInfo(vtDTO);
    }

    @PutMapping("/vt")
    public KurumsalVtInfo updateVt(@RequestBody KurumsalVtInfoDTO vtDTO) {
      return kurumsalVtInfoServiceImpl.updateKurumsalVtInfo(vtDTO);
    }

    @PutMapping("/deleteVt")
    public void deleteVt(@RequestBody KurumsalVtInfoDTO vtInfoDTO){
        kurumsalVtInfoServiceImpl.deleteKurumsalVtInfo(vtInfoDTO);
    }

}
