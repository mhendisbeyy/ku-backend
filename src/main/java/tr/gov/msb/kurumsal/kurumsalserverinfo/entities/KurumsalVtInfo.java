package tr.gov.msb.kurumsal.kurumsalserverinfo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "kurumsal_vt_info")
public class KurumsalVtInfo {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "service_adi")
	private String serviceAdi;

	@Column(name = "uygulama_adi")
	private String uygulamaAdi;
	@Column(name = "kullanici_adi")
	private String kullaniciAdi;

	@Column(name = "sifre")
	private String sifre;

	@Column(name = "aciklama")
	private String aciklama;

	@Column(name = "aktif")
	private boolean aktif;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "tip_id")
	private KurumsalVtInfoTip tip;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ortam_id")
	private KurumsalVtInfoOrtam ortam;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ag_id")
	private KurumsalServerInfoAg ag;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public KurumsalVtInfoTip getTip() {
		return tip;
	}

	public void setTip(KurumsalVtInfoTip tip) {
		this.tip = tip;
	}

	public KurumsalVtInfoOrtam getOrtam() {
		return ortam;
	}

	public void setOrtam(KurumsalVtInfoOrtam ortam) {
		this.ortam = ortam;
	}

	public KurumsalServerInfoAg getAg() {
		return ag;
	}

	public void setAg(KurumsalServerInfoAg ag) {
		this.ag = ag;
	}
}
