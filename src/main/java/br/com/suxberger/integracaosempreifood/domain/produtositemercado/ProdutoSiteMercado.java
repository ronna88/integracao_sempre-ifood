package br.com.suxberger.integracaosempreifood.domain.produtositemercado;

public class ProdutoSiteMercado {
	
	private String idLoja;

    private String departamento;
   
    private String categoria;
    
    private String subCategoria;
    
    private String marca;
    
    private String unidade;
    
    private String volume;
    
    private String codigoBarra;
    
    private String nome;
    
    private String valor;
   
    private String quantidadeEstoqueAtual;
   
    private String descricao;
   
    private String ativo;
   
    private String validadeProxima = "false";

	public String getIdLoja() {
		return idLoja;
	}

	public void setIdLoja(String idLoja) {
		this.idLoja = idLoja;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getSubCategoria() {
		return subCategoria;
	}

	public void setSubCategoria(String subCategoria) {
		this.subCategoria = subCategoria;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getUnidade() {
		return unidade;
	}

	public void setUnidade(String unidade) {
		this.unidade = unidade;
	}

	public String getVolume() {
		return volume;
	}

	public void setVolume(String volume) {
		this.volume = volume;
	}

	public String getCodigoBarra() {
		return codigoBarra;
	}

	public void setCodigoBarra(String codigoBarra) {
		this.codigoBarra = codigoBarra;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public String getQuantidadeEstoqueAtual() {
		return quantidadeEstoqueAtual;
	}

	public void setQuantidadeEstoqueAtual(String quantidadeEstoqueAtual) {
		this.quantidadeEstoqueAtual = quantidadeEstoqueAtual;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getAtivo() {
		return ativo;
	}

	public void setAtivo(String ativo) {
		this.ativo = ativo;
	}

	public String getValidadeProxima() {
		return validadeProxima;
	}

	public void setValidadeProxima(String validadeProxima) {
		this.validadeProxima = validadeProxima;
	}
}
