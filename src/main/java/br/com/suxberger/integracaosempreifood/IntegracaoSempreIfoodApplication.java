package br.com.suxberger.integracaosempreifood;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import br.com.suxberger.integracaosempreifood.domain.produto.Produto;
import br.com.suxberger.integracaosempreifood.infrastructure.rest.Comunicacao;

@SpringBootApplication
@EnableScheduling
public class IntegracaoSempreIfoodApplication {

	public static void main(String[] args) {
		SpringApplication.run(IntegracaoSempreIfoodApplication.class, args);
		
	}
	
	@Scheduled(fixedDelay = 600000*6*2)
	public static void teste() {
		Comunicacao c = new Comunicacao();
		
		//Produto[] arrayProdutos = c.buscarProdutos();
		//while(true) {
			c.enviarProdutos();
		//	try {
		//		Thread.sleep(7200000);
		//	} catch (InterruptedException e) {
		//		e.printStackTrace();
		//	}
		//}
	}

}
