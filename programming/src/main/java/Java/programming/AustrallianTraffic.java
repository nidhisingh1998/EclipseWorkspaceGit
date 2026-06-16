package Java.programming;

public class AustrallianTraffic implements CentralTraffic, ContinentalTraffic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AustrallianTraffic a = new AustrallianTraffic();
		CentralTraffic c=new AustrallianTraffic();
		a.Green();
		a.Red();
		a.FlashYellow();
		a.TrainSymbols();
		a.WalkOnSymbol();

	}
	public void WalkOnSymbol()
	{
		System.out.println("Walking");
	}

	@Override
	public void Red() {
		// TODO Auto-generated method stub
		System.out.println("Red meant vehicle need to stop");
		
	}

	@Override
	public void Green() {
		// TODO Auto-generated method stub
		System.out.println("Green means vehicle start running");
		
	}

	@Override
	public void FlashYellow() {
		// TODO Auto-generated method stub
		System.out.println("FlashYellow means vehicle ready for start runnung");
		
	}

	@Override
	public void TrainSymbols() {
		// TODO Auto-generated method stub
		System.out.println("ContinentalTraffic Flow");
		
	}
	

}
