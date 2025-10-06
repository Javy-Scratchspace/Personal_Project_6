public class Main {
    public static void main(String[] args) {
        // Create an instance of IsentropicFlowRocket
        IsentropicFlowRocket rocket = new IsentropicFlowRocket();

        rocket.setMassFlowRate(30, 20);
        double apogee = 1000; // in m
        double MACH_EXIT = 3.0;

        double exit_pressure = rocket.calculatePressureAtAltitude(apogee);
        double pressure_ratio = rocket.calculatePressureRatio(MACH_EXIT);
        double stagnationPressure = exit_pressure * pressure_ratio;


        // 0.3 critical mach number to use compressible flow equation
        // for (double i = 0.3; i < 2.0; i += 0.1) {
        //     double mach = i; 

        //     double expansion_ratio = rocket.calculateExpansionRatio(mach);
        //     System.out.printf("Mach: %.1f, Expansion Ratio: %.4f%n", mach, expansion_ratio);
        // }

        // Example usage of Material class
        // Material steel  = new Material(200e9, 250e6, 0.055845, 7850.0, 1540.0 + 273.15);
        // Material aluminum = new Material();

        // int force = 10; // Newtons
        
        // double steel_force = steel.calculateForce(aluminum, force);
        // double aluminum_force = aluminum.calculateForce(steel, force);

        // System.out.printf("Steel Force: %.4f N, Aluminum Force: %.4f N\nTotal Force: %.4f N\n", steel_force, aluminum_force, aluminum_force + steel_force);

        // double radius = 1; // meters
        // double pressure = 1e6; // Pascals
        // double thickness = 0.0635;
        // double temperature = 1000; // Kelvin

        // aluminum.setThickness(thickness);
        // steel.setThickness(thickness);

        // boolean isSteelDangerous = steel.isHoopBurst(pressure, radius);
        // boolean doesSteelMelt = steel.isMelted(temperature);
        // double steel_stress = steel.calculateHoopStress(pressure, radius);

        // boolean isAluminumDangerous = aluminum.isHoopBurst(pressure, radius);
        // boolean doesAluminumMelt = aluminum.isMelted(temperature);
        // double aluminum_stress = aluminum.calculateHoopStress(pressure, radius);

        // System.out.printf("Steel\n\tdangerous: %b, melted: %b, hoop: %.2f, strength: %.2f\nAluminum\n\tdangerous: %b, melted: %b, hoop: %.2f, strength: %.2f\n", isSteelDangerous, doesSteelMelt, steel_stress, steel.getYieldStrength(), isAluminumDangerous, doesAluminumMelt, aluminum_stress, aluminum.getYieldStrength());
    }
}

