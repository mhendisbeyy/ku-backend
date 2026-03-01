package tr.gov.msb.kurumsal.kurumsalserverinfo.dto;

public class KurumsalVtInfoDTO {
	private Long id;
	private Integer agIdNo;

	private Integer tipId;

	private Integer ortamId;
	private String serviceAdi;
	private String uygulamaAdi;
	private String kullaniciAdi;
	private String sifre;
	private String aciklama;
	private boolean aktif;
	private String agAdi;

	private String tipAdi;

	private String ortamAdi;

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

	public Integer getTipId() {
		return tipId;
	}

	public void setTipId(Integer tipId) {
		this.tipId = tipId;
	}

	public Integer getOrtamId() {
		return ortamId;
	}

	public void setOrtamId(Integer ortamId) {
		this.ortamId = ortamId;
	}

	public String getServiceAdi() {
		return serviceAdi;
	}

	public void setServiceAdi(String serviceAdi) {
		this.serviceAdi = serviceAdi;
	}

	public String getUygulamaAdi() {
		return uygulamaAdi;
	}

	public void setUygulamaAdi(String uygulamaAdi) {
		this.uygulamaAdi = uygulamaAdi;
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

	public String getAgAdi() {
		return agAdi;
	}

	public void setAgAdi(String agAdi) {
		this.agAdi = agAdi;
	}

	public String getTipAdi() {
		return tipAdi;
	}

	public void setTipAdi(String tipAdi) {
		this.tipAdi = tipAdi;
	}

	public String getOrtamAdi() {
		return ortamAdi;
	}

	public void setOrtamAdi(String ortamAdi) {
		this.ortamAdi = ortamAdi;
	}
}
