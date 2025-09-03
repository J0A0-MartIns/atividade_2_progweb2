package modelo;

import anotacao.Tabela;
import utils.ReflexaoTabela;

public abstract class SuperTabela<TypePK> {
	public String getPkName() {
		return ReflexaoTabela.getPkName(this);
	}
	@SuppressWarnings("unchecked")
	public TypePK getPk() {
		return (TypePK) ReflexaoTabela.getPkValue(this);
	}
	public void setPk(TypePK value) {
		ReflexaoTabela.setPkValue(this,value);
	}
	public String getTableName(){
		if(this.getClass().isAnnotationPresent(Tabela.class)){
			Tabela t = this.getClass().getAnnotation(Tabela.class);
			return t.nomeTabela();
		}
		return this.getClass().getSimpleName().toLowerCase();
	}

	public Boolean isCamposObrigatoriosPreenchidos(){
		return ReflexaoTabela.isCamposObrigatoriosPreenchidos(this);
	}
}
