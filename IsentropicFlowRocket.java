public class IsentropicFlowRocket extends Rocket{

    // IsentropicFlowRocket extends Rocket for specific isentropic flow calculations
    private double gamma; // Ratio of specific heats (Cp/Cv)
    private double gasConstant; // Specific gas constant for the propellant
    private double MDOT; 

    IsentropicFlowRocket() {
        this.gamma = 1.4; // Default value for air
        this.gasConstant = 287.05; // J/(kg*K) for air
        this.MDOT = 0.1; // Default mass flow rate in kg/s
    }

    IsentropicFlowRocket(double gamma, double molecular_weight, double MDOT) {
        this.gamma = gamma;
        this.gasConstant = universalGasConstant / molecular_weight;
        this.MDOT = MDOT;
    }

    public void setGamma(double cp, double cv) {
        this.gamma = cp / cv;
    }

    public void setGamma(double gamma) {
        this.gamma = gamma; 
    }

    public double getGamma() {
        return this.gamma;
    }

    public void setGasConstant(double molecular_weight) {
        this.gasConstant = universalGasConstant / molecular_weight;
    }

    public double getGasConstant() {
        return this.gasConstant; 
    }

    public void setMassFlowRate(double MDOT) {
        this.MDOT = MDOT;
    }

    public void setMassFlowRate(double MASS, double COMBUSTION_TIME) {
        this.MDOT = super.calculateMassFlowRate(MASS, COMBUSTION_TIME);
    }

    public double getMassFlowRate() {
        return this.MDOT;
    }
    
    // Given pressure ratio is p1/p2, this function inverts the pressure ratio for the formula
    public double calculateExitVelo(double temperature, double pressure_ratio, double velocity) {
        double term1 = 2 * this.gamma * this.gasConstant * temperature / (this.gamma - 1);
        double term2 = 1 - Math.pow(1/pressure_ratio, (this.gamma-1)/this.gamma);
        double term3 = Math.pow(velocity, 2);
        return Math.sqrt(term1 * term2 + term3); 
    }
    
    public double calculateExitVelo(double temperature, double pressure_ratio) {
        return this.calculateExitVelo(temperature, pressure_ratio, 0.0);
    }

    public double getTempAtMach(double MACH, double stagnationTemperature) {
        return stagnationTemperature / this.calculateTemperatureRatio(1.0, this.gamma);
    }
    
    // Method that calculates temperature ratio
    // Can be used to calculate enthalpy ratio
    public double calculateTemperatureRatio(double MACH, double CP) {
        return 1 + (Math.pow(MACH, 2) * this.gasConstant) / (2 * (CP - this.gasConstant));
    }

    public double calculateTemperatureRatio(double MACH) {
        return 1 + (Math.pow(MACH, 2) * (this.gamma - 1)) / 2;
    }

    // p2/p1
    public double calculatePressureRatio(double MACH) {
        return Math.pow(1 + (this.gamma - 1) * Math.pow(MACH, 2) / 2, this.gamma / (this.gamma - 1));
    }

    // Assuming mach = 1 at throat
    public double calculateExpansionRatio(double MACH_EXIT) {
        double term1 = 1 / MACH_EXIT;
        double term2 = 2 / (this.gamma + 1);
        double term3 = Math.pow(1 + (this.gamma - 1) * Math.pow(MACH_EXIT, 2) / 2, (this.gamma + 1) / (this.gamma - 1));
        return term1 * Math.sqrt(term2 * term3);
    }

    public double calculateMachNumber(double pressure_ratio) {
        return Math.sqrt((2 / (this.gamma - 1)) * (Math.pow(pressure_ratio, (this.gamma - 1) / this.gamma) - 1));
    }
}
