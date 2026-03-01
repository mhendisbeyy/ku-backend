package tr.gov.msb.kurumsal.kurumsalserverinfo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "kurumsal_vt_info_ortam")
public class KurumsalVtInfoOrtam {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "ortam")
	private String ortam;

	@Column(name = "aktif")
	private boolean aktif;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOrtam() {
		return ortam;
	}

	public void setOrtam(String ortam) {
		this.ortam = ortam;
	}

	public boolean isAktif() {
		return aktif;
	}

	public void setAktif(boolean aktif) {
		this.aktif = aktif;
	}
}
