package tr.gov.msb.kurumsal.kurumsalserverinfo.converter;

import tr.gov.msb.kurumsal.kurumsalserverinfo.dto.KurumsalServerInfoDTO;
import tr.gov.msb.kurumsal.kurumsalserverinfo.entities.KurumsalServerInfo;
import tr.gov.msb.kurumsal.common.utility.BaseUtils;

import java.util.ArrayList;
import java.util.List;

public class KurumsalServerInfoConverter {

    public List<KurumsalServerInfoDTO> kurumsalServerInfoListToKurumsalServerInfoDTOList(List<KurumsalServerInfo> kurumsalServerInfoList) {
        List<KurumsalServerInfoDTO> kurumsalServerInfoDTOList = new ArrayList<>();
        if (!BaseUtils.isEmpty(kurumsalServerInfoList)) {
            for (KurumsalServerInfo kurumsalServerInfo : kurumsalServerInfoList) {
                KurumsalServerInfoDTO kurumsalServerInfoDTO = new KurumsalServerInfoDTO();
                if (!BaseUtils.isEmpty(kurumsalServerInfo.getId())) {
                    kurumsalServerInfoDTO.setId(kurumsalServerInfo.getId());
                }
                if (!BaseUtils.isEmpty(kurumsalServerInfo.getAg())) {
                    kurumsalServerInfoDTO.setAgIdNo(Math.toIntExact(kurumsalServerInfo.getAg().getId()));
                }
                if (!BaseUtils.isEmpty(kurumsalServerInfo.getAciklama())) {
                    kurumsalServerInfoDTO.setAciklama(kurumsalServerInfo.getAciklama());
                }
                if (!BaseUtils.isEmpty(kurumsalServerInfo.isAktif())) {
                    kurumsalServerInfoDTO.setAktif(kurumsalServerInfo.isAktif());
                }
                if (!BaseUtils.isEmpty(kurumsalServerInfo.getKullaniciAdi())) {
                    kurumsalServerInfoDTO.setKullaniciAdi(kurumsalServerInfo.getKullaniciAdi());
                }
                if (!BaseUtils.isEmpty(kurumsalServerInfo.getSunucuAdi())) {
                    kurumsalServerInfoDTO.setSunucuAdi(kurumsalServerInfo.getSunucuAdi());
                }
                if (!BaseUtils.isEmpty(kurumsalServerInfo.getSifre())) {
                    kurumsalServerInfoDTO.setSifre(kurumsalServerInfo.getSifre());
                }
                if (!BaseUtils.isEmpty(kurumsalServerInfo.getSunucuIp())) {
                    kurumsalServerInfoDTO.setSunucuIp(kurumsalServerInfo.getSunucuIp());
                }
                if (!BaseUtils.isEmpty(kurumsalServerInfo.getOs())) {
                    kurumsalServerInfoDTO.setSunucuOsId(Math.toIntExact(kurumsalServerInfo.getOs().getId()));
                }
                if (!BaseUtils.isEmpty(kurumsalServerInfo.getUygulamaPath())) {
                    kurumsalServerInfoDTO.setUygulamaPath(kurumsalServerInfo.getUygulamaPath());
                }
                if (!BaseUtils.isEmpty((kurumsalServerInfo.getOs()))) {
                    kurumsalServerInfoDTO.setOsAdi(kurumsalServerInfo.getOs().getOs());
                }
                if (!BaseUtils.isEmpty((kurumsalServerInfo.getAg()))) {
                    kurumsalServerInfoDTO.setAgAdi(kurumsalServerInfo.getAg().getAg());
                }
                kurumsalServerInfoDTOList.add(kurumsalServerInfoDTO);
            }
        }
        return kurumsalServerInfoDTOList;
    }

    public KurumsalServerInfo kurumsalServerInfoDTOToKurumsalServerInfo(KurumsalServerInfoDTO kurumsalServerInfoDTO) {

        if (!BaseUtils.isEmpty(kurumsalServerInfoDTO)) {
            KurumsalServerInfo kurumsalServerInfo = new KurumsalServerInfo();
            if (!BaseUtils.isEmpty(kurumsalServerInfoDTO.getId())) {
                kurumsalServerInfo.setId(kurumsalServerInfoDTO.getId());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfoDTO.getUygulamaPath())) {
                kurumsalServerInfo.setUygulamaPath(kurumsalServerInfoDTO.getUygulamaPath());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfoDTO.getSunucuIp())) {
                kurumsalServerInfo.setSunucuIp(kurumsalServerInfoDTO.getSunucuIp());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfoDTO.getSifre())) {
                kurumsalServerInfo.setSifre(kurumsalServerInfoDTO.getSifre());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfoDTO.getAciklama())) {
                kurumsalServerInfo.setAciklama(kurumsalServerInfoDTO.getAciklama());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfoDTO.getSunucuAdi())) {
                kurumsalServerInfo.setSunucuAdi(kurumsalServerInfoDTO.getSunucuAdi());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfoDTO.getKullaniciAdi())) {
                kurumsalServerInfo.setKullaniciAdi(kurumsalServerInfoDTO.getKullaniciAdi());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfoDTO.isAktif())) {
                kurumsalServerInfo.setAktif(kurumsalServerInfoDTO.isAktif());
            }
            return kurumsalServerInfo;
        }
        return null;
    }

    public KurumsalServerInfoDTO kurumsalServerInfoToKurumsalServerInfoDTO(KurumsalServerInfo kurumsalServerInfo) {

        if (!BaseUtils.isEmpty(kurumsalServerInfo)) {
            KurumsalServerInfoDTO kurumsalServerInfoDTO = new KurumsalServerInfoDTO();
            if (!BaseUtils.isEmpty(kurumsalServerInfoDTO.getId())) {
                kurumsalServerInfoDTO.setId(kurumsalServerInfo.getId());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfo.getUygulamaPath())) {
                kurumsalServerInfoDTO.setUygulamaPath(kurumsalServerInfo.getUygulamaPath());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfo.getSunucuIp())) {
                kurumsalServerInfoDTO.setSunucuIp(kurumsalServerInfo.getSunucuIp());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfo.getSifre())) {
                kurumsalServerInfoDTO.setSifre(kurumsalServerInfo.getSifre());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfo.getAciklama())) {
                kurumsalServerInfoDTO.setAciklama(kurumsalServerInfo.getAciklama());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfo.getSunucuAdi())) {
                kurumsalServerInfoDTO.setSunucuAdi(kurumsalServerInfo.getSunucuAdi());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfo.getKullaniciAdi())) {
                kurumsalServerInfoDTO.setKullaniciAdi(kurumsalServerInfo.getKullaniciAdi());
            }
            if (!BaseUtils.isEmpty(kurumsalServerInfo.isAktif())) {
                kurumsalServerInfoDTO.setAktif(kurumsalServerInfo.isAktif());
            }
            return kurumsalServerInfoDTO;
        }
        return null;
    }
}
