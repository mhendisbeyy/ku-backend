package tr.gov.msb.kurumsal.kurumsalserverinfo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "kurumsal_server_info_os")
public class KurumsalServerInfoOs {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "os")
	private String os;

	@Column(name = "aktif")
	private boolean aktif;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOs() {
		return os;
	}

	public void setOs(String os) {
		this.os = os;
	}

	public boolean isAktif() {
		return aktif;
	}

	public void setAktif(boolean aktif) {
		this.aktif = aktif;
	}
}
