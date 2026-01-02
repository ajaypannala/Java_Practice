package atm;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AtmOperationImp implements AtmInterface {
	Atm atm = new Atm();
	Map<Double,String> mini=new HashMap<>();

	@Override
	public void Viewbalance() {
		 System.out.println("AvailableBalance"+atm.getBalance());
		// TODO Auto-generated method stub
		
	}

	@Override
	public void withdrawAmount(double withdrawAmount) {
		if(withdrawAmount == 500) {
			if(withdrawAmount <= atm.getBalance()) {
				System.out.println("collect the Cash" + withdrawAmount);
				atm.setBalance(atm.getBalance() - withdrawAmount);
				mini.put(withdrawAmount,"Amount withdraw");
				Viewbalance();
				
				
			}
			else {
				System.out.println("Insuffient Bal");
			}
		}
		else {
			System.out.println("Enter Amount in terms of 500");
		}
		
		// TODO Auto-generated method stub
		
	}

	@Override
	public void dipositAmount(double dipositAmount) {
		System.out.println("depositeAmount is:"+ dipositAmount);
		atm.setBalance(atm.getBalance()+ dipositAmount);
		mini.put(dipositAmount, "Deposited Successfully");
		Viewbalance();
		// TODO Auto-generated method stub
		
	}

	@Override
	public void viewMiniStatement() {
		Set<Double> set=mini.keySet();
		for(Double d:set) {
			System.out.println(d+"-"+mini.get(d));
		}
		
		// TODO Auto-generated method stub
		
	}
	
	

}
