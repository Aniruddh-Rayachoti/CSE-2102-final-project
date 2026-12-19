package c;

class HybridVehicle implements GasolineInterface, ElectricInterface{
	private double cpg = Double.NaN;
	private double miles = Double.NaN;
	private double gallons = Double.NaN;

	private double cpkwh = Double.NaN;
	private double totalElectricMiles = Double.NaN;
	private double totalkwh = Double.NaN;


	public HybridVehicle() {}

	@Override
	public void setCPG(double v){
	
	}

	@Override
	public double getCPG(){
		return 0.0;
	}

	@Override
	public void setMilesFromGas(double v){
		miles = v;
	}

	@Override
	public void setGallonsFromGas(double v){
		gallons = v;
	}

	@Override
	public double calcGasMPG(){
		double mpg = miles/gallons;
		return mpg;
	}


	@Override
	public void setCPKwh(double v){
	
	}

	@Override
	public double getCPKwh(){
		return 0.0;
	}
	@Override
	public void setElectricMiles(double v){
		totalElectricMiles = v;
	}

	@Override
	public void setTotalKwh(double v){
		totalkwh = v;
	}

	@Override
	public double calcGasMPGe(){
		return (totalElectricMiles / totalkwh) * 33.7;
	}
}