package com.daos.saps3;

import com.daos.saps3.infrastructure.entrypoiny.rest.input.Saps3Input;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class Saps3ApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void testCalcularScoreMinimo() {
		Saps3Input input = Saps3Input.builder()
				.idade(20)
				.localizacaoPreUTI("OPERATING_ROOM")
				.emUsoDrogasVasoativas(false)
				.admissaoNaoPlanejada(false)
				.statusCirurgico("NO_SURGERY")
				.escalaGlasgow(15)
				.frequenciaCardiaca(80)
				.pressaoArterialSistolica(130)
				.temperatura(36.5)
				.pao2(100.0)
				.fio2(0.21)
				.emVentilacaoMecanica(false)
				.build();
		
		// Offset (16) + Idade < 40 (0) + Outros (0) = 16
		assertEquals(16, input.calcularScoreTotal());
	}

	@Test
	void testCalcularScoreExemplo() {
		Saps3Input input = Saps3Input.builder()
				.idade(65) // 9 pts
				.diasHospitalizacaoAntesUTI(15) // 6 pts
				.localizacaoPreUTI("EMERGENCY_ROOM") // 5 pts
				.emUsoDrogasVasoativas(true) // 3 pts
				.admissaoNaoPlanejada(true) // 3 pts
				.statusCirurgico("EMERGENCY") // 6 pts
				.escalaGlasgow(5) // 10 pts
				.frequenciaCardiaca(165) // 7 pts
				.pressaoArterialSistolica(30) // 11 pts
				.temperatura(34.0) // 7 pts
				.bilirrubina(7.0) // 5 pts
				.creatinina(4.0) // 8 pts
				.leucocitos(20.0) // 2 pts
				.plaquetas(15) // 13 pts
				.ph(7.1) // 3 pts
				.emVentilacaoMecanica(true)
				.pao2(50.0)
				.fio2(0.6) // 50/0.6 = 83.3 < 100 => 11 pts
				.build();
		
		// 16 (offset) + 9 + 6 + 5 + 3 + 3 + 6 + 10 + 7 + 11 + 7 + 5 + 8 + 2 + 13 + 3 + 11 = 125
		assertEquals(125, input.calcularScoreTotal());
	}
}
