package pjAula10;

import java.util.Date;

/** 
 * Classe de Modelagem Conceitual
 */
public class Produto {
	//Atributos
	private int codProduto;
	@Propriedades (label = "Codigo do Produto", 
			labelUSA = "Product Key", 
			colunas = 10, 
			mensagemErro = "Codigo do Produto é inválido.", 
			ordem = 1)
	private String desc;
	@Propriedades (label = "Descrição do Produto", 
			labelUSA = "Description Product", 
			colunas = 50, 
			mensagemErro = "Descrição do Produto é inválida", 
			ordem = 1)
	private double qtdeEntrada;
	@Propriedades (label = "Quantidade de Entrada", 
			labelUSA = "Quanty", 
			colunas = 6, 
			mensagemErro = "Quantidade de Entrada informada é inválida", 
			ordem = 1)
	private double qtdeSaida;
	@Propriedades (label = "Quantidade de Saida", 
			labelUSA = "Quanty", 
			colunas = 6, 
			mensagemErro = "Quantidade de Saída informada é inválida", 
			ordem = 1)
	private boolean status;
	@Propriedades (label = "Localização", 
			labelUSA = "Location", 
			colunas = 15, 
			regex = "^[A-Za-z ]+$")
	private String endereco;
	private Date dataInclusao;
	
	public int getCodProduto() {
		return codProduto;
		
	//Métodos
	
	}
	public Date getDataInclusao() {
		return dataInclusao != null ? dataInclusao : new Date();
	}
	public void setDataInclusao(Date dataInclusao) {
		this.dataInclusao = dataInclusao;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public void setCodProduto(int codProduto) {
		this.codProduto = codProduto;
	}
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	public double getQtdeEntrada() {
		return qtdeEntrada;
	}
	public void setQtdeEntrada(double qtdeEntrada) {
		this.qtdeEntrada = qtdeEntrada;
	}
	public double getQtdeSaida() {
		return qtdeSaida;
	}
	public void setQtdeSaida(double qtdeSaida) {
		this.qtdeSaida = qtdeSaida;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	
}
