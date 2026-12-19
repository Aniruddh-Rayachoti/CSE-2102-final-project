package c;

public interface ElectricInterface  {
    double calcGasMPGe();
    void setElectricMiles(double totalElectricMiles);
    void setTotalKwh(double totalkwh);

    double getCPKwh();
    void setCPKwh(double kwh);
}