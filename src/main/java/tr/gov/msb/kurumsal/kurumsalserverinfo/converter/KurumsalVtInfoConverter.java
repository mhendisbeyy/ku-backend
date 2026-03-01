package tr.gov.msb.kurumsal.kurumsalserverinfo.converter;

import tr.gov.msb.kurumsal.common.utility.BaseUtils;
import tr.gov.msb.kurumsal.kurumsalserverinfo.dto.KurumsalVtInfoDTO;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalVtInfo;

import java.util.ArrayList;
import java.util.List;

public class KurumsalVtInfoConverter {

    public List<KurumsalVtInfoDTO> kurumsalVtInfoListToKurumsalVtInfoDTOList(List<KurumsalVtInfo> kurumsalVtInfoList) {
        List<KurumsalVtInfoDTO> kurumsalVtInfoDTOList = new ArrayList<>();
        if (!BaseUtils.isEmpty(kurumsalVtInfoList)) {
            for (KurumsalVtInfo kurumsalVtInfo : kurumsalVtInfoList) {
                KurumsalVtInfoDTO kurumsalVtInfoDTO = new KurumsalVtInfoDTO();
                if (!BaseUtils.isEmpty(kurumsalVtInfo.getId())) {
                    kurumsalVtInfoDTO.setId(kurumsalVtInfo.getId());
                }
                if (!BaseUtils.isEmpty(kurumsalVtInfo.getAg())) {
                    kurumsalVtInfoDTO.setAgIdNo(Math.toIntExact(kurumsalVtInfo.getAg().getId()));
                }
                if (!BaseUtils.isEmpty(kurumsalVtInfo.getAciklama())) {
                    kurumsalVtInfoDTO.setAciklama(kurumsalVtInfo.getAciklama());
                }
                if (!BaseUtils.isEmpty(kurumsalVtInfo.isAktif())) {
                    kurumsalVtInfoDTO.setAktif(kurumsalVtInfo.isAktif());
                }
                if (!BaseUtils.isEmpty(kurumsalVtInfo.getKullaniciAdi())) {
                    kurumsalVtInfoDTO.setKullaniciAdi(kurumsalVtInfo.getKullaniciAdi());
                }
                if (!BaseUtils.isEmpty(kurumsalVtInfo.getSifre())) {
                    kurumsalVtInfoDTO.setSifre(kurumsalVtInfo.getSifre());
                }
                if (!BaseUtils.isEmpty((kurumsalVtInfo.getAg()))) {
                    kurumsalVtInfoDTO.setAgAdi(kurumsalVtInfo.getAg().getAg());
                }
                if (!BaseUtils.isEmpty((kurumsalVtInfo.getTip()))) {
                    kurumsalVtInfoDTO.setTipAdi(kurumsalVtInfo.getTip().getTip());
                }
                if (!BaseUtils.isEmpty((kurumsalVtInfo.getTip()))) {
                    kurumsalVtInfoDTO.setTipId(Math.toIntExact(kurumsalVtInfo.getTip().getId()));
                }
                if (!BaseUtils.isEmpty((kurumsalVtInfo.getOrtam()))) {
                    kurumsalVtInfoDTO.setOrtamAdi(kurumsalVtInfo.getOrtam().getOrtam());
                }
                if (!BaseUtils.isEmpty((kurumsalVtInfo.getOrtam()))) {
                    kurumsalVtInfoDTO.setOrtamId(Math.toIntExact(kurumsalVtInfo.getOrtam().getId()));
                }
                if (!BaseUtils.isEmpty((kurumsalVtInfo.getUygulamaAdi()))) {
                    kurumsalVtInfoDTO.setUygulamaAdi(kurumsalVtInfo.getUygulamaAdi());
                }
                if (!BaseUtils.isEmpty((kurumsalVtInfo.getServiceAdi()))) {
                    kurumsalVtInfoDTO.setServiceAdi(kurumsalVtInfo.getServiceAdi());
                }
                kurumsalVtInfoDTOList.add(kurumsalVtInfoDTO);
            }
        }
        return kurumsalVtInfoDTOList;
    }

    public KurumsalVtInfo kurumsalVtInfoDTOToKurumsalVtInfo(KurumsalVtInfoDTO kurumsalVtInfoDTO) {

        if (!BaseUtils.isEmpty(kurumsalVtInfoDTO)) {
            KurumsalVtInfo kurumsalVtInfo = new KurumsalVtInfo();
            if (!BaseUtils.isEmpty(kurumsalVtInfoDTO.getId())) {
                kurumsalVtInfo.setId(kurumsalVtInfoDTO.getId());
            }
            if (!BaseUtils.isEmpty(kurumsalVtInfoDTO.getAciklama())) {
                kurumsalVtInfo.setAciklama(kurumsalVtInfoDTO.getAciklama());
            }
            if (!BaseUtils.isEmpty(kurumsalVtInfoDTO.isAktif())) {
                kurumsalVtInfo.setAktif(kurumsalVtInfoDTO.isAktif());
            }
            if (!BaseUtils.isEmpty(kurumsalVtInfoDTO.getKullaniciAdi())) {
                kurumsalVtInfo.setKullaniciAdi(kurumsalVtInfoDTO.getKullaniciAdi());
            }
            if (!BaseUtils.isEmpty(kurumsalVtInfoDTO.getSifre())) {
                kurumsalVtInfo.setSifre(kurumsalVtInfoDTO.getSifre());
            }
            if (!BaseUtils.isEmpty((kurumsalVtInfoDTO.getUygulamaAdi()))) {
                kurumsalVtInfo.setUygulamaAdi(kurumsalVtInfoDTO.getUygulamaAdi());
            }
            if (!BaseUtils.isEmpty((kurumsalVtInfoDTO.getServiceAdi()))) {
                kurumsalVtInfo.setServiceAdi(kurumsalVtInfoDTO.getServiceAdi());
            }
            return kurumsalVtInfo;
        }
        return null;
    }

    public KurumsalVtInfoDTO kurumsalVtInfoToKurumsalVtInfoDTO(KurumsalVtInfo kurumsalVtInfo) {

        if (!BaseUtils.isEmpty(kurumsalVtInfo)) {
            KurumsalVtInfoDTO kurumsalVtInfoDTO = new KurumsalVtInfoDTO();
            if (!BaseUtils.isEmpty(kurumsalVtInfo.getId())) {
                kurumsalVtInfoDTO.setId(kurumsalVtInfo.getId());
            }
            if (!BaseUtils.isEmpty(kurumsalVtInfo.getAciklama())) {
                kurumsalVtInfoDTO.setAciklama(kurumsalVtInfo.getAciklama());
            }
            if (!BaseUtils.isEmpty(kurumsalVtInfo.isAktif())) {
                kurumsalVtInfoDTO.setAktif(kurumsalVtInfo.isAktif());
            }
            if (!BaseUtils.isEmpty(kurumsalVtInfo.getKullaniciAdi())) {
                kurumsalVtInfoDTO.setKullaniciAdi(kurumsalVtInfo.getKullaniciAdi());
            }
            if (!BaseUtils.isEmpty(kurumsalVtInfo.getSifre())) {
                kurumsalVtInfoDTO.setSifre(kurumsalVtInfo.getSifre());
            }
            if (!BaseUtils.isEmpty((kurumsalVtInfo.getUygulamaAdi()))) {
                kurumsalVtInfoDTO.setUygulamaAdi(kurumsalVtInfo.getUygulamaAdi());
            }
            if (!BaseUtils.isEmpty((kurumsalVtInfo.getServiceAdi()))) {
                kurumsalVtInfoDTO.setServiceAdi(kurumsalVtInfo.getServiceAdi());
            }
            return kurumsalVtInfoDTO;
        }
        return null;
    }
}
