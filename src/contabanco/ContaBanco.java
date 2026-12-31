package contabanco;

public class ContaBanco {
	public int numConta;
    protected String tipoConta;
    private String nomeDono;
    private float saldo;
    private Boolean status;

    
    
    // ID PARA CADA CONTA
    static int c = 1;
    public ContaBanco() {
    	c++;
        this.numConta = c;
        this.saldo = 0;
        this.status=false; 
    }
    
    

    public int getNumConta() {
		return numConta;
	}




	public String getTipoConta() {
		return tipoConta;
	}




	public void setTipoConta(String tipoConta) {
		this.tipoConta = tipoConta;
	}



	public String getNomeDono() {
		return nomeDono;
	}



	public void setNomeDono(String nomeDono) {
		this.nomeDono = nomeDono;
	}




	public float getSaldo() {
		return saldo;
	}




	public Boolean getStatus() {
		return status;
	}




	//MÉTODOS


	public void abrirConta (String tipoConta, String nome){
        this.tipoConta= tipoConta;
        this.nomeDono = nome;
        if (tipoConta.equals("CC")){
            this.saldo = 50;
            this.status=true;
            System.out.println("Parabéns, você ganhou um presente, R$50,00! Seu saldo é de" + saldo);
        }
        else if (tipoConta.equals("CP")){
            this.saldo = 150;
            this.status=true;
            System.out.println("Parabéns, você ganhou um presente, R$150,00!");
        }
        
        else {
            this.status=false;
            System.out.println("Você escolheu uma opção inválida. ");
        }
        
    }

    public void fecharConta(){
        if (this.saldo !=0){
            System.out.println("Você precisa sacar todo o salado antes");
        }
        else {
            this.status = false;
            System.out.println("A sua conta foi fechada!");
        }
    }

    public void pagarMensalidade(){
        if (this.tipoConta.equals("CP")){
            saldo = saldo - 20;
        }
        else if (this.tipoConta.equals("CC")){
            saldo = saldo - 12;
        }
    }
    

    public void depositar(float valor){
        this.saldo = saldo + valor;
        System.out.println("O saldo atual é de R$ " + saldo);
    }

    public void sacar (float valor){
        if (this.saldo <valor) {
            System.out.println("Saldo insuficiente");
        }
        else {
            this.saldo = (saldo - valor);
            System.out.println("O saldo atual é de R$" + saldo);
        }
    }
    
    public void transferir(ContaBanco destino, float valor) {
    	 if (this.saldo >= valor) {

    	        this.saldo -= valor;

    	        destino.saldo += valor;

    	        System.out.println("Transferência realizada!");

    	    }
    	    else {
    	        System.out.println("Saldo insuficiente!");
    	    }
    }
    
    }



