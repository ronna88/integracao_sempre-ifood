package br.com.suxberger.integracaosempreifood.infrastructure.rest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import com.google.gson.Gson;

import br.com.suxberger.integracaosempreifood.domain.produto.Produto;
import br.com.suxberger.integracaosempreifood.domain.produtositemercado.ProdutoSiteMercado;
import br.com.suxberger.integracaosempreifood.domain.token.Token;


public class Comunicacao {
	
	
	
	public Produto[] buscarProdutos() {
		RestTemplate rt = new RestTemplate();
		System.out.println("entrou busca");
		UriComponents uri = UriComponentsBuilder.newInstance()
				.scheme("https")
				.host("casacaipira.sempretecnologia.com.br/includes/ws/ws_rest.php/buscaTabelaPrecosPdv/6283/1/0")
				.build();
		
		String s = rt.getForObject(uri.toUriString(), String.class);
		
		List<HttpMessageConverter<?>> messageConverters = new ArrayList<HttpMessageConverter<?>>();
		MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
		converter.setSupportedMediaTypes(Collections.singletonList(MediaType.ALL));
		messageConverters.add(converter);
		rt.setMessageConverters(messageConverters);
		
		String json = s.substring(s.indexOf("\"response\":")+11, s.length()-1);
		
		Gson gson = new Gson();		
		Produto[] p = gson.fromJson(json, Produto[].class);
		
	
		return p;
	}
	
	public void enviarProdutos(  ) {
		
		//TESTE
		Produto[] produtos = buscarProdutos();
		//=======================================================
		
		RestTemplate rt = new RestTemplate();
		System.out.println("entrou envio");
		
		//Gson gson = new Gson();
		
		List<Produto> listaSite = new ArrayList<Produto>();
		List<Produto> listaPadrao = new ArrayList<Produto>();
		
		List<Produto> listaProdutos = new ArrayList<Produto>();
		
		List<ProdutoSiteMercado> listaMercado = new ArrayList<ProdutoSiteMercado>();
		List<ProdutoSiteMercado> listaMercadoPadrao = new ArrayList<ProdutoSiteMercado>();
		
		int count = 0;
		for (Produto p : produtos) {
			if (p.getCodigoPersonalizado() == null || p.getCodigoPersonalizado().isEmpty()) {
				
			} else {
				listaProdutos.add(p);
			}
			
			if (p.getDescricao().equals("SITE")) {
				count ++;
				listaSite.add(p);
				
				ProdutoSiteMercado ifood = new ProdutoSiteMercado();
				ifood.setCategoria(p.getDescricaoGrupo());
				ifood.setCodigoBarra(p.getCodigoPersonalizado());
				ifood.setDepartamento(p.getDescricaoGrupo());
				ifood.setDescricao(p.getDescricao());
				ifood.setIdLoja("6802");
				ifood.setMarca(p.getDescricaoGrupo());
				ifood.setNome(p.getNomeProduto());
				ifood.setQuantidadeEstoqueAtual(p.getSaldoEstoque());
				ifood.setSubCategoria(p.getDescricaoGrupo());
				ifood.setUnidade(p.getDescricaoUnidade());
				ifood.setValidadeProxima("false");
				ifood.setAtivo("true");
				ifood.setValor(p.getValorUnidade()); 
				ifood.setVolume("");
				listaMercado.add(ifood);
			} else {
				if (p.getDescricao().equals("PADRAO")) {
					listaPadrao.add(p);
					
					ProdutoSiteMercado ifoodPadrao = new ProdutoSiteMercado();
					ifoodPadrao.setCategoria(p.getDescricaoGrupo());
					ifoodPadrao.setCodigoBarra(p.getCodigoPersonalizado());
					ifoodPadrao.setDepartamento(p.getDescricaoGrupo());
					ifoodPadrao.setDescricao(p.getDescricao());
					ifoodPadrao.setIdLoja("6802");
					ifoodPadrao.setMarca(p.getDescricaoGrupo());
					ifoodPadrao.setNome(p.getNomeProduto());
					ifoodPadrao.setQuantidadeEstoqueAtual(p.getSaldoEstoque());
					ifoodPadrao.setSubCategoria(p.getDescricaoGrupo());
					ifoodPadrao.setUnidade(p.getDescricaoUnidade());
					ifoodPadrao.setValidadeProxima("false");
					ifoodPadrao.setAtivo("true");
					ifoodPadrao.setValor(p.getValorUnidade());
					ifoodPadrao.setVolume("");
					listaMercadoPadrao.add(ifoodPadrao);
				}
			}
		}
		
		System.out.println("ACHOU COM DESCRICAO SITE: "+count);
		List<ProdutoSiteMercado> listaMercadoPadrao2 = new ArrayList<ProdutoSiteMercado>();
		
		/*
		int padrao = 0;
		for(Produto p : listaPadrao) {
			padrao++;
			System.out.println(p.getCodigoProduto());
			System.out.println(p.getNomeProduto());
			System.out.println(p.getDescricao());
			System.out.println(p.getValorUnidade());
			System.out.println("================================================================================");
		}
		System.out.println("TOTAL LISTA PADRAO: " + padrao);
		
		int site=0;
		for(Produto p : listaSite) {
			site++;
			System.out.println(p.getCodigoProduto());
			System.out.println(p.getNomeProduto());
			System.out.println(p.getDescricao());
			System.out.println(p.getValorUnidade());
			System.out.println("================================================================================");
		}
		System.out.println("TOTAL LISTA SITE: " + site);
		*/
		
		/*
		for (Produto p : listaSite) {
			
			for(Produto produto : listaPadrao) {
				
				if (p.getCodigoProduto().equals(produto.getCodigoProduto())) {
					System.out.println("////////////////////////////////////////////////////////////");
					p.setValorUnidade(produto.getValorUnidade());
					System.out.println(p.getCodigoProduto());
					System.out.println(p.getNomeProduto());
					System.out.println(p.getDescricao());
					System.out.println(p.getValorUnidade());
					
				}
				
			}
			
		}*/
		
		for (Produto p : listaPadrao) {
			ProdutoSiteMercado i = new ProdutoSiteMercado();
			i.setAtivo("false");
			i.setValor(p.getValorUnidade());
			for (Produto p2 : listaSite) {
				if (p.getCodigoProduto().equals(p2.getCodigoProduto())) {
					i.setAtivo("true");;
				}
			}
			i.setCategoria(p.getDescricaoGrupo());
			i.setCodigoBarra(p.getCodigoPersonalizado());
			i.setDepartamento(p.getDescricaoGrupo());
			i.setDescricao(p.getDescricao());
			i.setIdLoja("6802");
			i.setMarca(p.getDescricaoGrupo());
			i.setNome(p.getNomeProduto());
			i.setQuantidadeEstoqueAtual(p.getSaldoEstoque());
			i.setSubCategoria(p.getDescricaoGrupo());
			i.setUnidade(p.getDescricaoUnidade());
			i.setValidadeProxima("false");
			i.setVolume("");
			listaMercadoPadrao2.add(i);
			
		}
		
		
		/*
		for (Produto l : listaProdutos) {
			int teste = 0;
			for (Produto produto : listaSite) {
				if (l.getCodigoPersonalizado().equals(produto.getCodigoPersonalizado())) {
					teste++;
				}
			}
			
			if (teste > 0) {
				
			} else {
				listaSite.add(l);
				ProdutoSiteMercado ifood = new ProdutoSiteMercado();
				ifood.setCategoria(l.getDescricaoGrupo());
				ifood.setCodigoBarra(l.getCodigoPersonalizado());
				ifood.setDepartamento(l.getDescricaoGrupo());
				ifood.setDescricao(l.getDescricao());
				ifood.setIdLoja("6802");
				ifood.setMarca(l.getDescricaoGrupo());
				ifood.setNome(l.getNomeProduto());
				ifood.setQuantidadeEstoqueAtual(l.getSaldoEstoque());
				ifood.setSubCategoria(l.getDescricaoGrupo());
				ifood.setUnidade(l.getDescricaoUnidade());
				ifood.setValidadeProxima("false");
				ifood.setAtivo("false");
				ifood.setValor(l.getValorUnidade());
				ifood.setVolume("");
				listaMercado.add(ifood);
			}
		}
		*/
		
		for (ProdutoSiteMercado p : listaMercadoPadrao2) {
			System.out.println(p.getCodigoBarra() + " | " + p.getNome() + " | " + p.getValor() + " | " + p.getAtivo());
		}
		
		
		
		String url = "https://service.sitemercado.com.br/api/v1/oauth/token";
		String requestJson = "{\"client_id\": \"***REMOVIDO***\",\r\n" + 
				"    \"client_secret\": \"***REMOVIDO***\"}";
		
		HttpHeaders headersToken = new HttpHeaders();
		headersToken.setContentType(MediaType.APPLICATION_JSON);
		headersToken.setAccept(Arrays.asList(MediaType.APPLICATION_JSON)); 

		HttpEntity<String> entity = new HttpEntity<String>(requestJson,headersToken);
		Token answer = rt.postForObject(url, entity, Token.class);
		//System.out.println(answer.getAccess_token());
		
		headersToken.set("Authorization", "Bearer "+answer.getAccess_token());
		//HttpEntity<Object> requestEntity = new HttpEntity<Object>(listaMercado, headersToken);
		HttpEntity<Object> requestEntity = new HttpEntity<Object>(listaMercadoPadrao2, headersToken);
		
		ResponseEntity<List<ProdutoSiteMercado>> rateResponse = rt.exchange("https://service.sitemercado.com.br/api/v1/produtointegracao", HttpMethod.POST, requestEntity,new ParameterizedTypeReference<List<ProdutoSiteMercado>>() {});
		
		System.out.println(requestEntity.getBody());
		System.out.println(rateResponse.getStatusCode());
		
		//System.out.println("=========================================================================================================================");
		//for (ProdutoSiteMercado l : listaMercado) {
		//	System.out.println(gson.toJson(l));
		//}
		
		System.out.println("=========================================================================================================================");
	
		//TESTE
		produtos = null;
		//=================================
	}

}
