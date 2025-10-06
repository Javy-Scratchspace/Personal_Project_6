public class Material {
    private double modulus_of_elasticity; // Pascals
    private double yield_strength; // Pascals
    private double thickness; // Thickness in meters
    private double molecular_weight; // kg/mol
    private double density; // kg/m^3
    private double melting_point; // Kelvin
    private String material_name; // Name of material (steel, aluminum, etc.)

    Material(double modulus_of_elasticity, double yield_strength, double thickness, double molecular_weight, double density, double melting_point, String material_name) {
        this.modulus_of_elasticity = modulus_of_elasticity;
        this.yield_strength = yield_strength;
        this.thickness = thickness;
        this.molecular_weight = molecular_weight;
        this.density = density;
        this.melting_point = melting_point;
        this.material_name = material_name;
    }

    Material(double modulus_of_elasticity, double yield_strength, double thickness, double molecular_weight, double density, double melting_point) {
        this.modulus_of_elasticity = modulus_of_elasticity;
        this.yield_strength = yield_strength;
        this.thickness = thickness;
        this.molecular_weight = molecular_weight;
        this.density = density;
        this.melting_point = melting_point;
        this.material_name = "Custom Material"; // Default name for custom material
    }

    Material(double modulus_of_elasticity, double yield_strength, double molecular_weight, double density, double melting_point) {
        this.modulus_of_elasticity = modulus_of_elasticity;
        this.yield_strength = yield_strength;
        this.thickness = 0.01; // Base thickness in meters
        this.molecular_weight = molecular_weight;
        this.density = density;
        this.melting_point = melting_point;
        this.material_name = "Custom Material"; // Default name for custom material
    }

    Material() {
        this.modulus_of_elasticity = 69e9; // Pascals
        this.yield_strength = 11e6; // Pascals
        this.thickness = 0.01; // Base thickness in meters
        this.molecular_weight = .02698; // kg/mol
        this.density = 2700; // kg/m^3
        this.melting_point = 660.3 + 273.15; // Celsius to Kelvin
        this.material_name = "Aluminum"; // Default material
    }

    public void setModulusOfElasticity(double modulus_of_elasticity) {
        this.modulus_of_elasticity = modulus_of_elasticity; 
    }

    public double getModulusOfElasticity() {
        return this.modulus_of_elasticity;
    }

    public void setYieldStrength(double yield_strength) {
        this.yield_strength = yield_strength; 
    }

    public double getYieldStrength() {
        return this.yield_strength; 
    }

    public void setThickness(double thickness) {
        this.thickness = thickness; 
    }

    public double getThickness() {
        return this.thickness; 
    }

    public void setMolecularWeight(double molecular_weight) {
        this.molecular_weight = molecular_weight; 
    }

    public double getMolecularWeight() {
        return this.molecular_weight;
    }

    public void setDensity(double density)  {
        this.density = density; 
    }

    public double getDensity() {
        return this.density;
    }

    public void setMeltingPoint(double melting_point) {
        this.melting_point = melting_point; 
    }

    public double getMeltingPoint() {
        return this.melting_point; 
    }

    public void setMaterialName(String material_name) {
        this.material_name = material_name; 
    }

    public String getMaterialName() {
        return this.material_name;
    }

    public void changeMaterial(Material other) {
        this.modulus_of_elasticity = other.getModulusOfElasticity();
        this.yield_strength = other.getYieldStrength();
        this.molecular_weight = other.getMolecularWeight();
        this.density = other.getDensity();
        this.melting_point = other.getMeltingPoint();
        this.material_name = other.getMaterialName();
    }

    public double calculateStrain(double stress) {
        return stress / this.modulus_of_elasticity;
    }

    public double calculateStress(double strain) {
        return strain * this.modulus_of_elasticity;
    }

    public double calculateVolume(double mass) {
        return mass / this.density;
    }

    public double calculateMass(double volume) {
        return volume * this.density;
    }

    // Given that the other material has the same cross-sectional area
    public double calculateForce(Material other, double Force) {
        double ratio =  other.getModulusOfElasticity() / this.modulus_of_elasticity;
        return Force / (ratio + 1);
    }

    // Returns true if the temperature given exceeds the melting point of the material
    public boolean isMelted(double temperature, double safety_factor) {
        return temperature > this.melting_point / safety_factor; 
    }

    public boolean isMelted(double temperature) {
        return temperature > this.melting_point / 1.25;
    }

    // In the following methods, the radius is the internal radius of a cylinder
    public double calculateHoopStress(double pressure, double radius) {
        return pressure * radius / this.thickness; 
    }

    // Returns true if the hoop stress exceeds the yield strength of the material
    public boolean isHoopBurst(double pressure, double radius, double safety_factor) {
        return this.calculateHoopStress(pressure, radius) > this.yield_strength / safety_factor; 
    }

    public boolean isHoopBurst(double pressure, double radius) {
        return this.calculateHoopStress(pressure, radius) >this.yield_strength / 1.25;
    }

    public double calculateAxialStress(double pressure, double radius) {
        return pressure * radius / (2 * this.thickness); 
    }
}