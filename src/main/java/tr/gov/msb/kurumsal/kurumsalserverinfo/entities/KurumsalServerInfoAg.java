package tr.gov.msb.kurumsal.kurumsalserverinfo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "kurumsal_server_info_ag")
public class KurumsalServerInfoAg {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "ag")
	private String ag;

	@Column(name = "aktif")
	private boolean aktif;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAg() {
		return ag;
	}

	public void setAg(String ag) {
		this.ag = ag;
	}

	public boolean isAktif() {
		return aktif;
	}

	public void setAktif(boolean aktif) {
		this.aktif = aktif;
	}
}
