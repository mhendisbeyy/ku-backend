package tr.gov.msb.kurumsal.kurumsalserverinfo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "kurumsal_server_info")
public class KurumsalServerInfo {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "sunucu_adi")
	private String sunucuAdi;

	@Column(name = "sunucu_ip")
	private String sunucuIp;
	@Column(name = "kullanici_adi")
	private String kullaniciAdi;

	@Column(name = "sifre")
	private String sifre;


	@Column(name = "uygulama_path")
	private String uygulamaPath;

	@Column(name = "aciklama")
	private String aciklama;

	@Column(name = "aktif")
	private boolean aktif;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "sunucu_os_id")
	private KurumsalServerInfoOs os;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ag_id")
	private KurumsalServerInfoAg ag;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public KurumsalServerInfoOs getOs() {
		return os;
	}

	public void setOs(KurumsalServerInfoOs os) {
		this.os = os;
	}

	public KurumsalServerInfoAg getAg() {
		return ag;
	}

	public void setAg(KurumsalServerInfoAg ag) {
		this.ag = ag;
	}
}
