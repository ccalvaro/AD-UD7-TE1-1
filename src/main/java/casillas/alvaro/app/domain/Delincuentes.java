package casillas.alvaro.app.domain;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "delincuentes")
public class Delincuentes implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "alias")
	private String nickname;

	@Column(name = "nombre_real")
	private String realName;

	@Column(name = "anio_nacimiento")
	private int birthYear;

	@Column(name = "pais")
	private String country;

	@JsonBackReference
	@ManyToOne
	@JoinColumn(name = "id_grupo")
	private Grupos grupo;

	// Aniadir propiedad grupo_criminal al json
	public String getGrupoCriminal() {
		return grupo != null ? grupo.getName() : null;
	}

	public Delincuentes(String nickname, String realName, int birthYear, String country) {
		super();
		this.nickname = nickname;
		this.realName = realName;
		this.birthYear = birthYear;
		this.country = country;
	}

}
