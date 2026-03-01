package tr.gov.msb.kurumsal.kurumsalserverinfo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "kurumsal_vt_info_tip")
public class KurumsalVtInfoTip {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "tip")
	private String tip;

	@Column(name = "aktif")
	private boolean aktif;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTip() {
		return tip;
	}

	public void setTip(String tip) {
		this.tip = tip;
	}

	public boolean isAktif() {
		return aktif;
	}

	public void setAktif(boolean aktif) {
		this.aktif = aktif;
	}
}
