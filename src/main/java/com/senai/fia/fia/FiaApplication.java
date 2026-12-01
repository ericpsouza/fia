package com.senai.fia.fia;

import com.senai.fia.fia.entity.Carro;
import com.senai.fia.fia.entity.Piloto;
import com.senai.fia.fia.entity.TempoDeVolta;
import com.senai.fia.fia.repository.CarroRepostory;
import com.senai.fia.fia.repository.PilotoRepostory;
import com.senai.fia.fia.repository.TempoDeVoltaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

@SpringBootApplication
public class FiaApplication implements CommandLineRunner {

	@Autowired
    PilotoRepostory pilotoRepostory;
	@Autowired
    CarroRepostory carroRepostory;
	@Autowired
	TempoDeVoltaRepository TempoDeVoltaRepository;

	public static void main(String[] args) {
		SpringApplication.run(FiaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Carro carro = new Carro();
		Piloto piloto =  new Piloto();


		piloto.setNome("Saron");
		piloto.setCarteira("FIA 2026");
		piloto.setNumero(2);
		piloto.setPontuacao(0.0);
		piloto.setIdade(35);

		pilotoRepostory.save(piloto);

		List<Piloto> pilotos = pilotoRepostory.findAll();

		for (Piloto p : pilotos) {
			System.out.println(p);
		}


		carro.setMarca("Fiat");
		carro.setModelo("Strada");
		carro.setAno(2015);
		carro.setWhp(100);
		carro.setPeso(1000.0);
		carro.setIdentificador("SIX67");

        carroRepostory.save(carro);

		List<Carro> carros = carroRepostory.findAll();

		for (Carro c : carros) {
			System.out.println(c);
		}
		TempoDeVolta tempo_de_volta = new TempoDeVolta();

		tempo_de_volta.setMinuto(2);
		tempo_de_volta.setSegundo(15);
		tempo_de_volta.setMilesimo(500);
		tempo_de_volta.setPista("Interlagos");
		tempo_de_volta.setPiloto_id(piloto.getId());
		tempo_de_volta.setCarro_id(carro.getId());

		TempoDeVoltaRepository.save(tempo_de_volta);
		List<TempoDeVolta> tempos = TempoDeVoltaRepository.findAll();

		for (TempoDeVolta t : tempos) {
			System.out.println(t);
		}


	}



}
