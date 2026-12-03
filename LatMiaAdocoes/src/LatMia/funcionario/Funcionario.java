package LatMia.funcionario;

import LatMia.pessoa.Pessoa;

public class Funcionario extends Pessoa {

	private String login;
	private String senhaHash;
	
	
	public String getLogin() {
		return login;
	}
	public void setLogin(String login) {
		this.login = login;
	}
	public String getSenhaHash() {
		return senhaHash;
	}
	public void setSenhaHash(String senhaHash) {
		this.senhaHash = senhaHash;
	}
	
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Funcionario [login=");
		builder.append(login);
		builder.append(", senhaHash=");
		builder.append(senhaHash);
		builder.append(", toString()=");
		builder.append(super.toString());
		builder.append("]");
		return builder.toString();
	}
	
	
	
}
