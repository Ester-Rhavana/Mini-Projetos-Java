package contabanco;

public class Main {
    public static void main(String[] args) {
       
    	ContaBanco c1 = new ContaBanco();
    	c1.abrirConta("CP", "João");
    	c1.depositar(300);
    	c1.pagarMensalidade();
    	
    	ContaBanco c2 = new ContaBanco();
    	c2.abrirConta("CC", "Maria");
    	c2.depositar(500);
    	c2.pagarMensalidade();
    	c2.sacar(100);
    	
    	c2.transferir(c1, 30);
    	
    	System.out.println("CONTA 1");
        System.out.println("Número: " + c1.getNumConta());
        System.out.println("Dono: " + c1.getNomeDono());
        System.out.println("Saldo: " + c1.getSaldo());
        System.out.println("Status: " + c1.getStatus());

        System.out.println("\nCONTA 2");
        System.out.println("Número: " + c2.getNumConta());
        System.out.println("Dono: " + c2.getNomeDono());
        System.out.println("Saldo: " + c2.getSaldo());
        System.out.println("Status: " + c2.getStatus());
    	
    	
     
    }
}
