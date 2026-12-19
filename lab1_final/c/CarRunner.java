package c;

public class CarRunner {
	
   HybridVehicle hybridvehicle = new HybridVehicle();

	public CarRunner() {}


	public double calcGasMPG(double miles, double gallons){
		hybridvehicle.setMilesFromGas(miles);
		hybridvehicle.setGallonsFromGas(gallons);

		return hybridvehicle.calcGasMPG();
	}

	public double calcGasMPGe(double electricmiles, double totalkwh){
		hybridvehicle.setElectricMiles(electricmiles);
		hybridvehicle.setTotalKwh(totalkwh);

		return hybridvehicle.calcGasMPGe();
	}

	public double averageMPG(double miles, double gallons, double totalkwh){
		hybridvehicle.setMilesFromGas(miles);
		hybridvehicle.setGallonsFromGas(gallons);
		double mpg = hybridvehicle.calcGasMPG();

		hybridvehicle.setElectricMiles(miles);
		hybridvehicle.setTotalKwh(totalkwh);
		double mpge = hybridvehicle.calcGasMPGe();

		return (mpg + mpge) / 2.0;
	}

	public static void main(String[] args) {
		CarRunner carrunner = new CarRunner();
		double gasmpg = carrunner.calcGasMPG(120.0, 6.0);
        System.out.println("Miles Per Gallon = " + gasmpg);
    }
}