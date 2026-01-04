package casillas.alvaro.app.domain;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
@Table(name="grupos")
public class Grupos {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "nombre")
	private String name;

	@Column(name = "pais")
	private String country;

	@Column(name = "anio_fundacion")
	private int year;

	@JsonManagedReference
	@OneToMany(mappedBy = "grupo", cascade = CascadeType.ALL)
	List<Delincuentes> delincuentes = new ArrayList<>();

	public Grupos(String name, String country, int year) {
		super();
		this.name = name;
		this.country = country;
		this.year = year;
	}
	
}
