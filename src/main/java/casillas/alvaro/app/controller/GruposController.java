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

import casillas.alvaro.app.domain.Grupos;
import casillas.alvaro.app.repository.GruposRepository;

@RestController
@RequestMapping("api/grupos")
public class GruposController {
	
	@Autowired
	GruposRepository gruposRepository;

	@GetMapping({"/",""})
	public List<Grupos> index() {
		return gruposRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public Grupos show(@PathVariable("id") int id) {
		return gruposRepository.findById(id).orElse(null);
	}
	
	@PostMapping({"/",""})
	@ResponseStatus (HttpStatus.CREATED)
	public Grupos create(@RequestBody Grupos grupo) {
		return gruposRepository.save(grupo);
	}
	
	@PutMapping("/{id}")
	@ResponseStatus (HttpStatus.CREATED)
	public Grupos update(@RequestBody Grupos grupo, @PathVariable("id") int id) {
		
		Grupos tempGrupo = gruposRepository.findById(id).orElse(null);
		
		tempGrupo.setCountry(grupo.getCountry());
		tempGrupo.setDelincuentes(grupo.getDelincuentes());
		tempGrupo.setName(grupo.getName());
		tempGrupo.setYear(grupo.getYear());
		
		return gruposRepository.save(tempGrupo);
		
	}
	
	
	@DeleteMapping("/{id}")
	@ResponseStatus (HttpStatus.NO_CONTENT)
	public void delete(@PathVariable("id") int id) {
		gruposRepository.deleteById(id);
	}
	
	
	
}
