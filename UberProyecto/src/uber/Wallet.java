package uber;

import java.util.ArrayList;
import java.util.List;

public class Wallet {
    private String idWallet;
    private double saldo;
    private List<Bono> bonos; // Relación materializada con los bonos

    public Wallet(String id, double saldo) { 
        this.idWallet = id; 
        this.saldo = saldo; 
        this.bonos = new ArrayList<>();
    }
    
    public void depositar(double monto) { 
        this.saldo += monto; 
    }
}