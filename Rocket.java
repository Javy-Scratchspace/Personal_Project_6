public class Rocket {

    // Base class for rockets
    // This class can be extended for specific rocket types
    // No constructor is defined

    public static final double universalGasConstant = 8.31446261815324; // J/(kg*K)

    // Calculates thrust given mass flow, exhaust velo, exit pressure, ambient pressure, and area
    public double calculateThrust(double MDOT, double VE, double PE, double PA, double AREA) {
        return MDOT * VE + (PE - PA) * AREA;
    }

    // Uses effective exhaust velocity to calculate thrust
    public double calculateThrust(double MDOT, double C) {
        return MDOT * C;
    }
    
    // Additional methods for thrust components
    // Calculates moment thrust based on mass flow and exhaust velocity
    public double calculateMomentThrust(double MDOT, double VE) {
        return MDOT * VE;
    }
    
    // Calculates pressure thrust based on exit pressure, ambient pressure, and area
    public double calculatePressureThrust(double PE, double PA, double AREA) {
        return (PE - PA) * AREA;
    }

    public double calculateMassFlowRate(double MASS, double COMBUSTION_TIME) {
        return MASS / COMBUSTION_TIME; 
    }

    public double calculateMassFlowRate(double DENSITY, double CROSS_SECTIONAL_AREA, double VELO) {
        return DENSITY * CROSS_SECTIONAL_AREA * VELO; 
    }

    public double calculatePressure(double DENSITY, double MOLECULAR_WEIGHT, double TEMPERATURE) {
        return DENSITY * universalGasConstant * TEMPERATURE / MOLECULAR_WEIGHT;
    }

    public double calculatePressure(double MASS, double VOLUME, double MOLECULAR_WEIGHT, double TEMPERATURE) {
        return this.calculatePressure(MASS/VOLUME, MOLECULAR_WEIGHT, TEMPERATURE);
    }

    public double calculateR(double MOLECULAR_WEIGHT) {
        return universalGasConstant / MOLECULAR_WEIGHT;
    }

    public double calculateGamma(double CP, double CV) {
        return CP / CV;
    }

    // Method that will use nozzle inlet and exit conditions to calculate exit velocity
    public double calculateExitVelo(double GAMMA, double TEMPERATURE, double PRESSURE_RATIO, double MOLECULAR_WEIGHT) {
        double R = calculateR(MOLECULAR_WEIGHT);
        double term1 = 2 * GAMMA / (GAMMA - 1);
        double term2 = R * TEMPERATURE; 
        double term3 = 1 - Math.pow(1/PRESSURE_RATIO, (GAMMA - 1) / GAMMA);
        return Math.sqrt(term1 * term2 * term3);
    }

    public double calculateSpeedOfSound(double GAMMA, double R, double TEMPERATURE) {
        return Math.sqrt(GAMMA * R * TEMPERATURE);
    }

    public double calculateMachNumber(double V, double A) {
        return V / A; 
    }

    public double calculateIdealApogee(double desiredApogee, double desiredPercentage) {
        return desiredApogee * (1 - desiredPercentage);
    }

    public double calculateIdealApogee(double desiredApogee) {
        return desiredApogee * 0.8;
    }

    public double calculatePressureAtAltitude(double altitude, double percentage) {
        return 101325 * Math.pow(1 - 2.25577e-5 * calculateIdealApogee(altitude, percentage), 5.25588);
    }

    // Returns pressure in pascals
    public double calculatePressureAtAltitude(double altitude) {
        return 101325 * Math.pow(1 - 2.25577e-5 * calculateIdealApogee(altitude), 5.25588);
    }
}
