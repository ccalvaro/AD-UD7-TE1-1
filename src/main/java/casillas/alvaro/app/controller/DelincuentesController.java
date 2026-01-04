package casillas.alvaro.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import casillas.alvaro.app.domain.Delincuentes;
import casillas.alvaro.app.repository.DelincuentesRepository;
import casillas.alvaro.app.repository.GruposRepository;

@RestController
@RequestMapping("api/delincuentes")
public class DelincuentesController {

	@Autowired
	DelincuentesRepository delincuentesRepository;

	@Autowired
	GruposRepository gruposRepository;

	@GetMapping({ "/", "" })
	public List<Delincuentes> index() {
		return delincuentesRepository.findAll();
	}

	@GetMapping("/{id}")
	public Delincuentes show(@PathVariable("id") int id) {
		return delincuentesRepository.findById(id).orElse(null);
	}

	@PostMapping({ "", "/" })
	@ResponseStatus(HttpStatus.CREATED)
	public Delincuentes create(@RequestBody Delincuentes delincuente) {
		return delincuentesRepository.save(delincuente);
	}

	@PutMapping("/{id}")
	@ResponseStatus(HttpStatus.CREATED)
	public Delincuentes update(@RequestBody Delincuentes delincuente, @PathVariable("id") int id) {

		Delincuentes tempDelincuente = delincuentesRepository.findById(id).orElse(null);

		tempDelincuente.setNickname(delincuente.getNickname());
		tempDelincuente.setRealName(delincuente.getRealName());
		tempDelincuente.setBirthYear(delincuente.getBirthYear());
		tempDelincuente.setCountry(delincuente.getCountry());
		tempDelincuente.setGrupo(delincuente.getGrupo());

		return delincuentesRepository.save(tempDelincuente);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable("id") int id) {
		delincuentesRepository.deleteById(id);
	}

}
