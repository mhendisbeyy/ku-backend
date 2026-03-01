package tr.gov.msb.kurumsal.kurumsalserverinfo.dto;

public class KurumsalServerInfoDTO {
	private Long id;
	private Integer agIdNo;
	private String sunucuAdi;
	private String sunucuIp;
	private Integer sunucuOsId;
	private String kullaniciAdi;
	private String sifre;
	private String uygulamaPath;
	private String aciklama;
	private boolean aktif;
	private String  osAdi;
	private String agAdi;


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getAgIdNo() {
		return agIdNo;
	}

	public void setAgIdNo(Integer agIdNo) {
		this.agIdNo = agIdNo;
	}

	public String getSunucuAdi() {
		return sunucuAdi;
	}

	public void setSunucuAdi(String sunucuAdi) {
		this.sunucuAdi = sunucuAdi;
	}

	public String getSunucuIp() {
		return sunucuIp;
	}

	public void setSunucuIp(String sunucuIp) {
		this.sunucuIp = sunucuIp;
	}

	public Integer getSunucuOsId() {
		return sunucuOsId;
	}

	public void setSunucuOsId(Integer sunucuOsId) {
		this.sunucuOsId = sunucuOsId;
	}

	public String getKullaniciAdi() {
		return kullaniciAdi;
	}

	public void setKullaniciAdi(String kullaniciAdi) {
		this.kullaniciAdi = kullaniciAdi;
	}

	public String getSifre() {
		return sifre;
	}

	public void setSifre(String sifre) {
		this.sifre = sifre;
	}

	public String getUygulamaPath() {
		return uygulamaPath;
	}

	public void setUygulamaPath(String uygulamaPath) {
		this.uygulamaPath = uygulamaPath;
	}

	public String getAciklama() {
		return aciklama;
	}

	public void setAciklama(String aciklama) {
		this.aciklama = aciklama;
	}

	public boolean isAktif() {
		return aktif;
	}

	public void setAktif(boolean aktif) {
		this.aktif = aktif;
	}

	public String getOsAdi() {
		return osAdi;
	}

	public void setOsAdi(String osAdi) {
		this.osAdi = osAdi;
	}

	public String getAgAdi() {
		return agAdi;
	}

	public void setAgAdi(String agAdi) {
		this.agAdi = agAdi;
	}
}
